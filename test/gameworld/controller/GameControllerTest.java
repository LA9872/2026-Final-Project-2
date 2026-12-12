package gameworld.controller;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.KeyEvent;
import javax.swing.JPanel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import gameworld.model.Direction;
import gameworld.model.GameObject;
import gameworld.model.GameObjectFactory;
import gameworld.model.GameObjectType;
import gameworld.model.GameWorld;

class GameControllerTest {

	private GameWorld world;
	private GameController controller;
	private GameObject first;
	private GameObject second;

	@BeforeEach
	void setUp() {
		world = new GameWorld(800, 800);
		GameObjectFactory factory = new GameObjectFactory(100, 100, 4);
		first = factory.create(GameObjectType.TYPE_D, 100, 100);
		second = factory.create(GameObjectType.TYPE_C, 300, 300);
		world.addGameObject(first);
		world.addGameObject(second);
		controller = new GameController(world, new JPanel()); // view has size 0, so world keeps 800x800
	}

	@Test
	void tabSelectsNextObject() {
		controller.handleKeyPressed(KeyEvent.VK_TAB);
		assertSame(second, world.getSelected());
	}

	@Test
	void arrowKeyMovesSelectedObjectUntilReleased() {
		controller.handleKeyPressed(KeyEvent.VK_DOWN);
		controller.tick();
		assertEquals(104, first.getY());
		controller.handleKeyReleased(KeyEvent.VK_DOWN);
		controller.tick();
		assertEquals(104, first.getY());
	}

	@Test
	void keyBindingsTranslateArrowKeys() {
		assertEquals(Direction.UP, KeyBindings.toDirection(KeyEvent.VK_UP));
		assertEquals(Direction.DOWN, KeyBindings.toDirection(KeyEvent.VK_DOWN));
		assertEquals(Direction.LEFT, KeyBindings.toDirection(KeyEvent.VK_LEFT));
		assertEquals(Direction.RIGHT, KeyBindings.toDirection(KeyEvent.VK_RIGHT));
		assertEquals(Direction.NONE, KeyBindings.toDirection(KeyEvent.VK_A));
	}
}
