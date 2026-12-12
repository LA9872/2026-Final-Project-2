package gameworld.model;

/**
 * Moves an object in the direction the user is currently steering it.
 * The object only moves while an arrow key is held, and GameObject.steer()
 * already filters out directions the object is not allowed to move in.
 */
public class UserControlledMovement implements MovementStrategy {

	@Override
	public void move(GameObject gameObject, GameWorld world) {
		Direction requested = gameObject.getRequestedDirection();
		if (requested == Direction.NONE) {
			return;
		}
		gameObject.setDirection(requested);
		gameObject.step(requested, world);
	}
}
