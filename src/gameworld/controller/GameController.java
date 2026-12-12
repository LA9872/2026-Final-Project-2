package gameworld.controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JComponent;
import javax.swing.Timer;

import gameworld.model.Direction;
import gameworld.model.GameWorld;

/**
 * The Controller: turns keyboard input into model actions and runs the game loop
 * (update the model, then ask the view to repaint).
 */
public class GameController extends KeyAdapter {

	private static final int TICK_MILLIS = 25;

	private final GameWorld world;
	private final JComponent view;
	private final Timer gameLoop;

	public GameController(GameWorld world, JComponent view) {
		this.world = world;
		this.view = view;
		this.gameLoop = new Timer(TICK_MILLIS, e -> tick());
		view.addKeyListener(this);
	}

	public void start() {
		gameLoop.start();
		view.requestFocusInWindow();
	}

	/** One frame of the game loop. */
	void tick() {
		if (view.getWidth() > 0 && view.getHeight() > 0) {
			world.setSize(view.getWidth(), view.getHeight());
		}
		world.update();
		view.repaint();
	}

	@Override
	public void keyPressed(KeyEvent e) {
		handleKeyPressed(e.getKeyCode());
	}

	@Override
	public void keyReleased(KeyEvent e) {
		handleKeyReleased(e.getKeyCode());
	}

	/** Kept separate from the KeyEvent so it can be unit tested. */
	void handleKeyPressed(int keyCode) {
		if (keyCode == KeyBindings.SELECT_NEXT) {
			world.selectNext();
			return;
		}
		Direction d = KeyBindings.toDirection(keyCode);
		if (d != Direction.NONE) {
			world.steerSelected(d);
		}
	}

	void handleKeyReleased(int keyCode) {
		if (KeyBindings.toDirection(keyCode) != Direction.NONE) {
			world.stopSelected();
		}
	}
}
