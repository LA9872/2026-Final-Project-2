package gameworld.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The Model: holds every GameObject, the size of the world, and which object is selected.
 * It knows nothing about Swing, so it can be unit tested on its own.
 */
public class GameWorld {

	private final List<GameObject> gameObjects = new ArrayList<>();
	private int width;
	private int height;
	private int selectedIndex = -1;

	public GameWorld(int width, int height) {
		setSize(width, height);
	}

	/** Adds an object. The first object added becomes the selected one. */
	public void addGameObject(GameObject gameObject) {
		if (gameObject == null) {
			throw new IllegalArgumentException("gameObject cannot be null");
		}
		gameObjects.add(gameObject);
		if (selectedIndex == -1) {
			selectedIndex = 0;
			gameObject.select();
		}
	}

	/** Moves the highlight to the next object (wrapping around), as the TAB key does. */
	public void selectNext() {
		if (gameObjects.isEmpty()) {
			return;
		}
		gameObjects.get(selectedIndex).deselect();
		selectedIndex = (selectedIndex + 1) % gameObjects.size();
		gameObjects.get(selectedIndex).select();
	}

	/** @return the selected object, or null if the world is empty */
	public GameObject getSelected() {
		return selectedIndex == -1 ? null : gameObjects.get(selectedIndex);
	}

	/** Passes a steering request (arrow key) to the selected object. */
	public void steerSelected(Direction d) {
		GameObject selected = getSelected();
		if (selected != null) {
			selected.steer(d);
		}
	}

	/** Stops the selected object's user-driven movement (arrow key released). */
	public void stopSelected() {
		GameObject selected = getSelected();
		if (selected != null) {
			selected.stopSteering();
		}
	}

	/** Advances every object by one game tick. */
	public void update() {
		for (GameObject gameObject : gameObjects) {
			gameObject.update(this);
		}
	}

	public void setSize(int width, int height) {
		if (width < 0 || height < 0) {
			throw new IllegalArgumentException("size cannot be negative");
		}
		this.width = width;
		this.height = height;
	}

	public int getWidth() { return width; }
	public int getHeight() { return height; }

	/** Read-only view of the objects, for drawing. */
	public List<GameObject> getGameObjects() {
		return Collections.unmodifiableList(gameObjects);
	}
}
