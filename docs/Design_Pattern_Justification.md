# Design Pattern Justification

Game World uses two design patterns: **Strategy** and **Factory**. Strategy is the core one. Every GameObject holds a reference to the `MovementStrategy` interface and hands each step of movement to it. The concrete strategies are `AutonomousMovement`, `StationaryMovement` and `UserControlledMovement`. I chose Strategy because Task 3 requires an object to switch at runtime between its own behavior and user control, then go back to its original behavior when it loses the highlight. With Strategy, that switch is one reference swap inside `select()` and `deselect()`, with no `if`/`switch` chains on object type. The `GameObjectFactory` (Factory pattern) is the only class that names the concrete subclasses. Everything else asks for a `GameObjectType` and gets back a `GameObject`.

These patterns meet the required OOP standards:

- **Encapsulation:** every field in `GameObject` and `GameWorld` is private. Position changes only through `step()` and `setPosition()`. Direction changes only through `setDirection()`, which rejects directions the object may not use. The object list is handed out as an unmodifiable view.
- **Inheritance:** `Type_A`–`Type_D_GameObject` extend the abstract `GameObject`. They inherit all shared state and behavior (movement within bounds, selection, steering) and only define their allowed directions and default strategy.
- **Polymorphism:** `GameWorld`, `GameCanvas` and `GameController` work only with `GameObject` and `MovementStrategy` references. For example, `world.update()` calls `update()` on each `GameObject`, and each one runs whichever strategy it holds.
- **Abstraction:** high-level classes depend only on the abstract `GameObject` class and the `MovementStrategy` interface, never on the low-level movement logic.
