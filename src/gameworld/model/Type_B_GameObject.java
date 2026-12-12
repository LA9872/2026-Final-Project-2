package gameworld.model;

import java.util.List;

/** Moves up, down, left and right on its own (it travels around the edges of the window). */
public class Type_B_GameObject extends GameObject {

	private static final List<Direction> ALLOWED =
			directions(Direction.UP, Direction.RIGHT, Direction.DOWN, Direction.LEFT);

	public Type_B_GameObject(int x, int y, int width, int height, int speed) {
		super(x, y, width, height, speed);
	}

	@Override
	public List<Direction> getAllowedDirections() { return ALLOWED; }

	@Override
	protected MovementStrategy createDefaultStrategy() { return new AutonomousMovement(); }

	@Override
	public GameObjectType getType() { return GameObjectType.TYPE_B; }
}
