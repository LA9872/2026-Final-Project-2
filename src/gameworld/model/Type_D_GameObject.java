package gameworld.model;

import java.util.List;

/** Only moves when the user steers it with the arrow keys (up, down, left, right). */
public class Type_D_GameObject extends GameObject {

	private static final List<Direction> ALLOWED =
			directions(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT);

	public Type_D_GameObject(int x, int y, int width, int height, int speed) {
		super(x, y, width, height, speed);
	}

	@Override
	public List<Direction> getAllowedDirections() { return ALLOWED; }

	@Override
	protected MovementStrategy createDefaultStrategy() { return new StationaryMovement(); }

	@Override
	public GameObjectType getType() { return GameObjectType.TYPE_D; }
}
