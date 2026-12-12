package gameworld;

import javax.swing.SwingUtilities;

import gameworld.controller.GameController;
import gameworld.model.GameObjectFactory;
import gameworld.model.GameObjectType;
import gameworld.model.GameWorld;
import gameworld.view.GameCanvas;
import gameworld.view.GameWindow;
import gameworld.view.SpriteLibrary;

/**
 * Starts the Game World: builds the Model, View and Controller and connects them.
 * In Eclipse: right-click this file > Run As > Java Application.
 */
public class MyMain {

	private static final int WINDOW_SIZE = 800;
	private static final int SPEED = 4;

	public static void main(String[] args) {
		SwingUtilities.invokeLater(MyMain::launch);
	}

	private static void launch() {
		SpriteLibrary sprites = new SpriteLibrary();
		GameWorld world = new GameWorld(WINDOW_SIZE, WINDOW_SIZE);
		GameObjectFactory factory = new GameObjectFactory(sprites.getMaxWidth(), sprites.getMaxHeight(), SPEED);

		// The first object added is highlighted by default
		world.addGameObject(factory.create(GameObjectType.TYPE_A, 50, 50));
		world.addGameObject(factory.create(GameObjectType.TYPE_B, 300, 0));
		world.addGameObject(factory.create(GameObjectType.TYPE_C, 50, 550));
		world.addGameObject(factory.create(GameObjectType.TYPE_D, 400, 300));

		GameCanvas canvas = new GameCanvas(world, sprites);
		GameWindow window = new GameWindow("Game World", canvas, WINDOW_SIZE, WINDOW_SIZE);
		GameController controller = new GameController(world, canvas);

		window.show();
		controller.start();
	}
}
