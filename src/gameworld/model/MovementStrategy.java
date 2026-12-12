package gameworld.model;

/**
 * Strategy design pattern: a family of interchangeable movement algorithms.
 * A GameObject delegates each step of movement to whichever strategy it currently holds,
 * so it can switch between its own autonomous behavior and user control at runtime.
 */
public interface MovementStrategy {

	/**
	 * Moves the given object one step inside the bounds of the given world.
	 */
	void move(GameObject gameObject, GameWorld world);
}
