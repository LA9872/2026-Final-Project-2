package gameworld.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.Icon;
import javax.swing.JComponent;

import gameworld.model.GameObject;
import gameworld.model.GameWorld;

/**
 * The View: draws the current state of the GameWorld. It only reads the model;
 * it never changes it.
 */
public class GameCanvas extends JComponent {

	private static final long serialVersionUID = 1L;
	private static final Color HIGHLIGHT_COLOR = Color.RED;
	private static final int HIGHLIGHT_THICKNESS = 3;

	private final transient GameWorld world;
	private final transient SpriteLibrary sprites;

	public GameCanvas(GameWorld world, SpriteLibrary sprites) {
		this.world = world;
		this.sprites = sprites;
		setFocusable(true);
		// Let the TAB key reach our KeyListener instead of moving Swing's focus
		setFocusTraversalKeysEnabled(false);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.WHITE);
		g.fillRect(0, 0, getWidth(), getHeight());

		for (GameObject o : world.getGameObjects()) {
			Icon icon = sprites.getSprite(o.getType(), o.getDirection());
			// Center the image inside the object's bounding box
			int drawX = o.getX() + (o.getWidth() - icon.getIconWidth()) / 2;
			int drawY = o.getY() + (o.getHeight() - icon.getIconHeight()) / 2;
			icon.paintIcon(this, g, drawX, drawY);

			if (o.isSelected()) {
				drawHighlight((Graphics2D) g.create(), o);
			}
		}
	}

	/** Draws a square around the selected object. */
	private void drawHighlight(Graphics2D g2, GameObject o) {
		g2.setColor(HIGHLIGHT_COLOR);
		g2.setStroke(new BasicStroke(HIGHLIGHT_THICKNESS));
		g2.drawRect(o.getX(), o.getY(), o.getWidth() - 1, o.getHeight() - 1);
		g2.dispose();
	}
}
