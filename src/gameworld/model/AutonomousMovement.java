package gameworld.model;

import java.util.List;

/**
 * Moves an object on its own. It keeps going in its current direction and, when it
 * reaches the edge of the world, turns to the next direction in its allowed list.
 * <ul>
 *   <li>Type A (UP, DOWN) bounces up and down.</li>
 *   <li>Type C (LEFT, RIGHT) bounces left and right.</li>
 *   <li>Type B (UP, RIGHT, DOWN, LEFT) travels around the edges of the window.</li>
 * </ul>
 */
public class AutonomousMovement implements MovementStrategy {

	@Override
	public void move(GameObject gameObject, GameWorld world) {
		List<Direction> allowed = gameObject.getAllowedDirections();
		if (allowed.isEmpty()) {
			return;
		}
		Direction current = gameObject.getDirection();
		if (!allowed.contains(current)) {
			current = allowed.get(0);
			gameObject.setDirection(current);
		}

		boolean hitEdge = gameObject.step(current, world);
		if (hitEdge) {
			int next = (allowed.indexOf(current) + 1) % allowed.size();
			gameObject.setDirection(allowed.get(next));
		}
	}
}
