package gameworld.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameObjectTest {

	private static final int SIZE = 100;
	private static final int SPEED = 5;
	private GameWorld world;
	private GameObjectFactory factory;

	@BeforeEach
	void setUp() {
		world = new GameWorld(500, 500);
		factory = new GameObjectFactory(SIZE, SIZE, SPEED);
	}

	// ----- Autonomous behavior -----

	@Test
	void typeAMovesVerticallyOnly() {
		GameObject a = factory.create(GameObjectType.TYPE_A, 200, 200);
		a.update(world);
		assertEquals(200, a.getX());
		assertEquals(195, a.getY()); // starts moving UP
	}

	@Test
	void typeABouncesAtTopEdge() {
		GameObject a = factory.create(GameObjectType.TYPE_A, 200, 3);
		a.update(world);
		assertEquals(0, a.getY());
		assertEquals(Direction.DOWN, a.getDirection());
		a.update(world);
		assertEquals(5, a.getY());
	}

	@Test
	void typeCMovesHorizontallyAndBouncesAtLeftEdge() {
		GameObject c = factory.create(GameObjectType.TYPE_C, 2, 200);
		assertEquals(Direction.LEFT, c.getDirection());
		c.update(world);
		assertEquals(0, c.getX());
		assertEquals(200, c.getY());
		assertEquals(Direction.RIGHT, c.getDirection());
	}

	@Test
	void typeBTurnsThroughAllFourDirections() {
		GameObject b = factory.create(GameObjectType.TYPE_B, 0, 0);
		assertEquals(Direction.UP, b.getDirection());
		b.update(world); // already at top -> turns right
		assertEquals(Direction.RIGHT, b.getDirection());
		b.setPosition(400, 0);
		b.update(world); // at right edge (500 - 100) -> turns down
		assertEquals(Direction.DOWN, b.getDirection());
		b.setPosition(400, 400);
		b.update(world); // at bottom -> turns left
		assertEquals(Direction.LEFT, b.getDirection());
		b.setPosition(0, 400);
		b.update(world); // at left -> turns up
		assertEquals(Direction.UP, b.getDirection());
	}

	@Test
	void typeDStaysStillWhenNotSelected() {
		GameObject d = factory.create(GameObjectType.TYPE_D, 200, 200);
		for (int i = 0; i < 10; i++) {
			d.update(world);
		}
		assertEquals(200, d.getX());
		assertEquals(200, d.getY());
	}

	@Test
	void objectNeverLeavesTheWorld() {
		GameObject b = factory.create(GameObjectType.TYPE_B, 250, 250);
		for (int i = 0; i < 2000; i++) {
			b.update(world);
			assertTrue(b.getX() >= 0 && b.getX() + b.getWidth() <= world.getWidth());
			assertTrue(b.getY() >= 0 && b.getY() + b.getHeight() <= world.getHeight());
		}
	}

	// ----- User control -----

	@Test
	void selectedObjectStopsItsAutonomousMovement() {
		GameObject a = factory.create(GameObjectType.TYPE_A, 200, 200);
		a.select();
		a.update(world);
		assertEquals(200, a.getY());
		assertTrue(a.getCurrentStrategy() instanceof UserControlledMovement);
	}

	@Test
	void selectedObjectMovesInAnAllowedSteeredDirection() {
		GameObject a = factory.create(GameObjectType.TYPE_A, 200, 200);
		a.select();
		a.steer(Direction.DOWN);
		a.update(world);
		assertEquals(205, a.getY());
		assertEquals(Direction.DOWN, a.getDirection());
	}

	@Test
	void selectedObjectIgnoresDirectionsItIsNotAllowed() {
		GameObject a = factory.create(GameObjectType.TYPE_A, 200, 200);
		a.select();
		a.steer(Direction.LEFT); // Type A can only go up/down
		a.update(world);
		assertEquals(200, a.getX());
		assertEquals(200, a.getY());

		GameObject c = factory.create(GameObjectType.TYPE_C, 200, 200);
		c.select();
		c.steer(Direction.UP); // Type C can only go left/right
		c.update(world);
		assertEquals(200, c.getY());
	}

	@Test
	void steeringIsIgnoredWhenNotSelected() {
		GameObject d = factory.create(GameObjectType.TYPE_D, 200, 200);
		d.steer(Direction.RIGHT);
		d.update(world);
		assertEquals(200, d.getX());
	}

	@Test
	void stopSteeringStopsMovement() {
		GameObject d = factory.create(GameObjectType.TYPE_D, 200, 200);
		d.select();
		d.steer(Direction.RIGHT);
		d.update(world);
		d.stopSteering();
		d.update(world);
		assertEquals(205, d.getX());
	}

	@Test
	void deselectRestoresOriginalBehavior() {
		GameObject c = factory.create(GameObjectType.TYPE_C, 200, 200);
		MovementStrategy original = c.getCurrentStrategy();
		c.select();
		c.deselect();
		assertSame(original, c.getCurrentStrategy());
		assertFalse(c.isSelected());
		c.update(world);
		assertNotEquals(200, c.getX()); // moving on its own again
	}

	@Test
	void constructorRejectsInvalidSizeAndSpeed() {
		assertThrows(IllegalArgumentException.class, () -> new Type_A_GameObject(0, 0, 0, 10, 1));
		assertThrows(IllegalArgumentException.class, () -> new Type_A_GameObject(0, 0, 10, 10, -1));
	}
}
