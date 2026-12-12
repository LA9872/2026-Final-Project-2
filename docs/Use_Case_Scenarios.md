# Use-Case Scenarios: Game World

**Actor:** User (the person playing the game).
**System:** The Game World application.

---

## UC-1: Launch the Game World
- **Primary actor:** User
- **Precondition:** The project and its `images` folder are installed.
- **Main success scenario:**
  1. The user starts the application (runs `MyMain`).
  2. The system opens an 800 × 800 window.
  3. The system creates one Type A, one Type B, one Type C and one Type D GameObject and places them on the canvas.
  4. The system highlights the first GameObject created (Type A) with a red square.
  5. The system starts the game loop. Every unselected object begins its own movement.
- **Postcondition:** The game is running, with exactly one highlighted object.
- **Alternative flow:** 2a. The images folder is missing → the objects are drawn with no image (the program does not crash).

## UC-2: Watch the autonomous movement
- **Primary actor:** User
- **Precondition:** UC-1 is complete.
- **Main success scenario:**
  1. On every tick (25 ms), the system moves each unselected object one step in its current direction.
  2. Type A moves up and down, turning around at the top and bottom edges.
  3. Type C moves left and right, turning around at the left and right edges.
  4. Type B moves up, right, down and left in turn, travelling around the edges of the window.
  5. Type D stays still until the user controls it.
  6. The system redraws each object with the image for the direction it is facing.
- **Postcondition:** No object ever leaves the window.

## UC-3: Select the next GameObject (TAB)
- **Primary actor:** User
- **Precondition:** At least one GameObject exists and one is highlighted.
- **Main success scenario:**
  1. The user presses TAB.
  2. The system removes the highlight from the current object, which goes back to its original behavior.
  3. The system highlights the next object in creation order and places it under user control.
- **Alternative flows:**
  - 3a. The last object was highlighted → the highlight wraps to the first object.
  - 1a. No objects exist → nothing happens.
- **Postcondition:** Exactly one object is highlighted.

## UC-4: Steer the highlighted GameObject
- **Primary actor:** User
- **Precondition:** An object is highlighted.
- **Main success scenario:**
  1. The user presses and holds an arrow key.
  2. The system checks that the direction is one of the object's assigned directions.
  3. On each tick, the system moves the object in that direction, stopping at the window edge, and shows the matching image.
  4. The user releases the arrow key.
  5. The system stops the object.
- **Alternative flow:** 2a. The direction is not allowed (e.g. LEFT for Type A, UP for Type C) → the key is ignored and the object does not move.
- **Postcondition:** The highlighted object has moved only in its assigned directions. The other objects keep their own behavior.

## UC-5: Release control of a GameObject
- **Primary actor:** User
- **Precondition:** An object is highlighted and under user control.
- **Main success scenario:**
  1. The user presses TAB (UC-3).
  2. The system clears the object's steering and gives it back its original movement strategy.
  3. From where it currently is, the object resumes its original behavior (Types A, B and C move on their own; Type D stays still).

## UC-6: Close the application
- **Primary actor:** User
- **Main success scenario:**
  1. The user closes the window.
  2. The system stops the game loop and exits.

---

## Use-case diagram (text form)

```
            +--------------------- Game World ----------------------+
            |  (UC-1 Launch Game World)                             |
            |  (UC-2 Watch autonomous movement)                     |
  User ---- |  (UC-3 Select next GameObject [TAB])                  |
            |  (UC-4 Steer highlighted GameObject [arrows])         |
            |  (UC-5 Release control) --<<include>>--> (UC-3)       |
            |  (UC-6 Close application)                             |
            +-------------------------------------------------------+
```
