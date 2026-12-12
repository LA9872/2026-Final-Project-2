package gameworld.model;

import java.util.List;

/** Moves up and down on its own. */
public class Type_A_GameObject extends GameObject {

	private static final List<Direction> ALLOWED = directions(Direction.UP, Direction.DOWN);

	public Type_A_GameObject(int x, int y, int width, int height, int speed) {
		super(x, y, width, height, speed);
	}

	@Override
	public List<Direction> getAllowedDirections() { return ALLOWED; }

	@Override
	protected MovementStrategy createDefaultStrategy() { return new AutonomousMovement(); }

	@Override
	public GameObjectType getType() { return GameObjectType.TYPE_A; }
}
