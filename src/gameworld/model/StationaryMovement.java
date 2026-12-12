package gameworld.model;

/**
 * The autonomous behavior of an object that only moves when the user steers it
 * (Type D): it stays where it is.
 */
public class StationaryMovement implements MovementStrategy {

	@Override
	public void move(GameObject gameObject, GameWorld world) {
		// Intentionally does nothing: the object waits for the user.
	}
}
