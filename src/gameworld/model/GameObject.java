package gameworld.model;

import java.util.Collections;
import java.util.List;

/**
 * Abstract parent of every object in the Game World.
 * Holds the shared state (position, size, speed, direction, selection) and the shared
 * behavior (moving within bounds, selection, steering). Subclasses only say which
 * directions they may move in and what their autonomous behavior is.
 */
public abstract class GameObject {

	private int x;
	private int y;
	private final int width;
	private final int height;
	private final int speed;
	private Direction direction;
	private Direction requestedDirection = Direction.NONE;
	private boolean selected;

	private final MovementStrategy defaultStrategy;
	private final MovementStrategy userStrategy = new UserControlledMovement();
	private MovementStrategy currentStrategy;

	protected GameObject(int x, int y, int width, int height, int speed) {
		if (width <= 0 || height <= 0) {
			throw new IllegalArgumentException("width and height must be positive");
		}
		if (speed < 0) {
			throw new IllegalArgumentException("speed cannot be negative");
		}
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.speed = speed;
		this.direction = getAllowedDirections().get(0);
		this.defaultStrategy = createDefaultStrategy();
		this.currentStrategy = defaultStrategy;
	}

	// ---------- What each subclass must define ----------

	/** The directions this kind of object is allowed to move in, in the order it cycles through them. */
	public abstract List<Direction> getAllowedDirections();

	/** The behavior this object follows when the user is not controlling it. */
	protected abstract MovementStrategy createDefaultStrategy();

	/** Which of the four kinds of GameObject this is. */
	public abstract GameObjectType getType();

	// ---------- Shared behavior ----------

	/** Advances this object by one game tick using its current movement strategy. */
	public void update(GameWorld world) {
		currentStrategy.move(this, world);
	}

	/**
	 * Moves one step (speed pixels) in the given direction and keeps the object inside the world.
	 * @return true if the object reached the edge of the world
	 */
	boolean step(Direction d, GameWorld world) {
		int newX = x + d.getDx() * speed;
		int newY = y + d.getDy() * speed;
		int maxX = Math.max(0, world.getWidth() - width);
		int maxY = Math.max(0, world.getHeight() - height);

		boolean hitEdge = false;
		if (newX <= 0) { newX = 0; hitEdge |= d == Direction.LEFT; }
		if (newX >= maxX) { newX = maxX; hitEdge |= d == Direction.RIGHT; }
		if (newY <= 0) { newY = 0; hitEdge |= d == Direction.UP; }
		if (newY >= maxY) { newY = maxY; hitEdge |= d == Direction.DOWN; }

		x = newX;
		y = newY;
		return hitEdge;
	}

	/** Puts this object under user control (it becomes the highlighted object). */
	public void select() {
		selected = true;
		requestedDirection = Direction.NONE;
		currentStrategy = userStrategy;
	}

	/** Releases user control; the object goes back to its original behavior. */
	public void deselect() {
		selected = false;
		requestedDirection = Direction.NONE;
		currentStrategy = defaultStrategy;
	}

	/**
	 * Asks the object to move in a direction. Ignored unless the object is selected
	 * and the direction is one it is allowed to move in.
	 */
	public void steer(Direction d) {
		if (selected && getAllowedDirections().contains(d)) {
			requestedDirection = d;
		}
	}

	/** Stops user-driven movement (called when the arrow key is released). */
	public void stopSteering() {
		requestedDirection = Direction.NONE;
	}

	// ---------- Getters and controlled setters ----------

	public int getX() { return x; }
	public int getY() { return y; }
	public int getWidth() { return width; }
	public int getHeight() { return height; }
	public int getSpeed() { return speed; }
	public boolean isSelected() { return selected; }
	public Direction getDirection() { return direction; }
	public Direction getRequestedDirection() { return requestedDirection; }
	public MovementStrategy getCurrentStrategy() { return currentStrategy; }

	/** Sets the facing/moving direction; only allowed directions are accepted. */
	protected void setDirection(Direction d) {
		if (getAllowedDirections().contains(d)) {
			direction = d;
		}
	}

	/** Places the object at a position (used when it is first added and in tests). */
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}

	/** Helper for subclasses to build an unmodifiable list of directions. */
	protected static List<Direction> directions(Direction... ds) {
		return Collections.unmodifiableList(List.of(ds));
	}
}
