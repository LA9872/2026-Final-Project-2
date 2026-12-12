package gameworld.view;

import java.util.EnumMap;
import java.util.Map;
import javax.swing.Icon;
import javax.swing.ImageIcon;

import gameworld.model.Direction;
import gameworld.model.GameObjectType;

/**
 * Loads the provided .png images once and hands out the right one for a
 * given object type and facing direction.
 */
public class SpriteLibrary {

	private static final String IMAGE_FOLDER = "images/";

	private final Map<GameObjectType, Map<Direction, Icon>> sprites = new EnumMap<>(GameObjectType.class);

	public SpriteLibrary() {
		// NOTE: in the provided images, the *_Left.png files point RIGHT and the
		// *_Right.png files point LEFT, so they are mapped by the way they actually face.
		put(GameObjectType.TYPE_A, Direction.UP, "Type_A_Up.png");
		put(GameObjectType.TYPE_A, Direction.DOWN, "Type_A_Down.png");

		put(GameObjectType.TYPE_B, Direction.UP, "Type_B__Up.png");
		put(GameObjectType.TYPE_B, Direction.DOWN, "Type_B_Down.png");
		put(GameObjectType.TYPE_B, Direction.LEFT, "Type_B_Right.png");
		put(GameObjectType.TYPE_B, Direction.RIGHT, "Type_B_Left.png");

		put(GameObjectType.TYPE_C, Direction.LEFT, "Type_C_Right.png");
		put(GameObjectType.TYPE_C, Direction.RIGHT, "Type_C_Left.png");

		put(GameObjectType.TYPE_D, Direction.UP, "Type_D_Up.png");
		put(GameObjectType.TYPE_D, Direction.DOWN, "Type_D_Down.png");
		put(GameObjectType.TYPE_D, Direction.LEFT, "Type_D_Right.png");
		put(GameObjectType.TYPE_D, Direction.RIGHT, "Type_D_Left.png");
	}

	private void put(GameObjectType type, Direction d, String fileName) {
		sprites.computeIfAbsent(type, t -> new EnumMap<>(Direction.class))
				.put(d, new ImageIcon(IMAGE_FOLDER + fileName));
	}

	/** The image for a type facing a direction (falls back to any image of that type). */
	public Icon getSprite(GameObjectType type, Direction d) {
		Map<Direction, Icon> byDirection = sprites.get(type);
		Icon icon = byDirection.get(d);
		return icon != null ? icon : byDirection.values().iterator().next();
	}

	/** The largest width of any image, so every object gets the same bounding box. */
	public int getMaxWidth() {
		int max = 1;
		for (Map<Direction, Icon> m : sprites.values()) {
			for (Icon icon : m.values()) {
				max = Math.max(max, icon.getIconWidth());
			}
		}
		return max;
	}

	/** The largest height of any image. */
	public int getMaxHeight() {
		int max = 1;
		for (Map<Direction, Icon> m : sprites.values()) {
			for (Icon icon : m.values()) {
				max = Math.max(max, icon.getIconHeight());
			}
		}
		return max;
	}
}
