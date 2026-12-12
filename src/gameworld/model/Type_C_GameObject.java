package gameworld.model;

import java.util.List;

/** Moves left and right on its own. */
public class Type_C_GameObject extends GameObject {

	private static final List<Direction> ALLOWED = directions(Direction.LEFT, Direction.RIGHT);

	public Type_C_GameObject(int x, int y, int width, int height, int speed) {
		super(x, y, width, height, speed);
	}

	@Override
	public List<Direction> getAllowedDirections() { return ALLOWED; }

	@Override
	protected MovementStrategy createDefaultStrategy() { return new AutonomousMovement(); }

	@Override
	public GameObjectType getType() { return GameObjectType.TYPE_C; }
}
