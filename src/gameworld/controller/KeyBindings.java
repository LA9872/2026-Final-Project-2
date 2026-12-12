package gameworld.controller;

import java.awt.event.KeyEvent;

import gameworld.model.Direction;

/** Shared keyboard-control constants (the only static state in the program). */
public final class KeyBindings {

	public static final int SELECT_NEXT = KeyEvent.VK_TAB;
	public static final int MOVE_UP = KeyEvent.VK_UP;
	public static final int MOVE_DOWN = KeyEvent.VK_DOWN;
	public static final int MOVE_LEFT = KeyEvent.VK_LEFT;
	public static final int MOVE_RIGHT = KeyEvent.VK_RIGHT;

	private KeyBindings() {
		// constants only
	}

	/** Translates an arrow key code into a Direction (NONE for any other key). */
	public static Direction toDirection(int keyCode) {
		switch (keyCode) {
			case MOVE_UP: return Direction.UP;
			case MOVE_DOWN: return Direction.DOWN;
			case MOVE_LEFT: return Direction.LEFT;
			case MOVE_RIGHT: return Direction.RIGHT;
			default: return Direction.NONE;
		}
	}
}
