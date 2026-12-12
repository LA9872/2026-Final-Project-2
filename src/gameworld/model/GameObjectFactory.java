package gameworld.model;

/**
 * Factory design pattern: the single place that knows how to construct each kind of GameObject.
 * Callers ask for a GameObjectType and get back a GameObject reference, so they never
 * depend on the concrete subclasses.
 */
public class GameObjectFactory {

	private final int width;
	private final int height;
	private final int speed;

	/**
	 * @param width  width of every object's bounding box
	 * @param height height of every object's bounding box
	 * @param speed  pixels moved per game tick
	 */
	public GameObjectFactory(int width, int height, int speed) {
		this.width = width;
		this.height = height;
		this.speed = speed;
	}

	public GameObject create(GameObjectType type, int x, int y) {
		switch (type) {
			case TYPE_A: return new Type_A_GameObject(x, y, width, height, speed);
			case TYPE_B: return new Type_B_GameObject(x, y, width, height, speed);
			case TYPE_C: return new Type_C_GameObject(x, y, width, height, speed);
			case TYPE_D: return new Type_D_GameObject(x, y, width, height, speed);
			default: throw new IllegalArgumentException("Unknown type: " + type);
		}
	}
}
