package gameworld.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GameObjectFactoryTest {

	private final GameObjectFactory factory = new GameObjectFactory(120, 90, 3);

	@Test
	void createsTheRightSubclassForEachType() {
		assertInstanceOf(Type_A_GameObject.class, factory.create(GameObjectType.TYPE_A, 0, 0));
		assertInstanceOf(Type_B_GameObject.class, factory.create(GameObjectType.TYPE_B, 0, 0));
		assertInstanceOf(Type_C_GameObject.class, factory.create(GameObjectType.TYPE_C, 0, 0));
		assertInstanceOf(Type_D_GameObject.class, factory.create(GameObjectType.TYPE_D, 0, 0));
	}

	@Test
	void appliesPositionSizeAndSpeed() {
		GameObject o = factory.create(GameObjectType.TYPE_C, 10, 20);
		assertEquals(10, o.getX());
		assertEquals(20, o.getY());
		assertEquals(120, o.getWidth());
		assertEquals(90, o.getHeight());
		assertEquals(3, o.getSpeed());
		assertEquals(GameObjectType.TYPE_C, o.getType());
	}

	@Test
	void eachTypeHasItsAssignedDirections() {
		assertEquals(2, factory.create(GameObjectType.TYPE_A, 0, 0).getAllowedDirections().size());
		assertEquals(4, factory.create(GameObjectType.TYPE_B, 0, 0).getAllowedDirections().size());
		assertFalse(factory.create(GameObjectType.TYPE_C, 0, 0).getAllowedDirections().contains(Direction.UP));
		assertTrue(factory.create(GameObjectType.TYPE_D, 0, 0).getAllowedDirections().contains(Direction.LEFT));
	}
}
