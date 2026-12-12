package gameworld.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameWorldTest {

	private GameWorld world;
	private GameObjectFactory factory;

	@BeforeEach
	void setUp() {
		world = new GameWorld(800, 800);
		factory = new GameObjectFactory(100, 100, 4);
	}

	@Test
	void emptyWorldHasNoSelectionAndTabDoesNothing() {
		assertNull(world.getSelected());
		assertDoesNotThrow(() -> world.selectNext());
		assertDoesNotThrow(() -> world.steerSelected(Direction.UP));
		assertDoesNotThrow(() -> world.stopSelected());
	}

	@Test
	void firstObjectAddedIsSelectedByDefault() {
		GameObject first = factory.create(GameObjectType.TYPE_A, 0, 0);
		GameObject second = factory.create(GameObjectType.TYPE_B, 0, 0);
		world.addGameObject(first);
		world.addGameObject(second);
		assertSame(first, world.getSelected());
		assertTrue(first.isSelected());
		assertFalse(second.isSelected());
	}

	@Test
	void selectNextMovesHighlightAndWrapsAround() {
		GameObject a = factory.create(GameObjectType.TYPE_A, 0, 0);
		GameObject b = factory.create(GameObjectType.TYPE_B, 0, 0);
		GameObject c = factory.create(GameObjectType.TYPE_C, 0, 0);
		world.addGameObject(a);
		world.addGameObject(b);
		world.addGameObject(c);

		world.selectNext();
		assertSame(b, world.getSelected());
		assertFalse(a.isSelected());
		assertTrue(b.isSelected());

		world.selectNext();
		world.selectNext();
		assertSame(a, world.getSelected());
		assertTrue(a.isSelected());
		assertFalse(c.isSelected());
	}

	@Test
	void onlyOneObjectIsSelectedAtATime() {
		for (GameObjectType t : GameObjectType.values()) {
			world.addGameObject(factory.create(t, 0, 0));
		}
		for (int i = 0; i < 6; i++) {
			world.selectNext();
			long count = world.getGameObjects().stream().filter(GameObject::isSelected).count();
			assertEquals(1, count);
		}
	}

	@Test
	void steerSelectedOnlyMovesTheSelectedObject() {
		GameObject d1 = factory.create(GameObjectType.TYPE_D, 100, 100);
		GameObject d2 = factory.create(GameObjectType.TYPE_D, 400, 400);
		world.addGameObject(d1);
		world.addGameObject(d2);
		world.steerSelected(Direction.RIGHT);
		world.update();
		assertEquals(104, d1.getX());
		assertEquals(400, d2.getX());
	}

	@Test
	void gameObjectListCannotBeModifiedFromOutside() {
		world.addGameObject(factory.create(GameObjectType.TYPE_A, 0, 0));
		assertThrows(UnsupportedOperationException.class,
				() -> world.getGameObjects().add(factory.create(GameObjectType.TYPE_B, 0, 0)));
	}

	@Test
	void rejectsNullObjectAndNegativeSize() {
		assertThrows(IllegalArgumentException.class, () -> world.addGameObject(null));
		assertThrows(IllegalArgumentException.class, () -> world.setSize(-1, 10));
	}
}
