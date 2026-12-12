package gameworld.view;

import javax.swing.JFrame;

/** The application window that holds the GameCanvas. */
public class GameWindow {

	private final JFrame frame;

	public GameWindow(String title, GameCanvas canvas, int width, int height) {
		frame = new JFrame(title);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(canvas);
		frame.setSize(width, height);
		frame.setLocationRelativeTo(null);
	}

	public void show() {
		frame.setVisible(true);
	}
}
