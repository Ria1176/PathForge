# STDLIB.md

## PathForge — Standard Library and Zero-Dependency Report

PathForge was developed for the Zero Dependency 2026 Hackathon.

The project uses only the Java Development Kit (JDK) standard library. No Maven, Gradle, NuGet, third-party runtime libraries, game engines, or external frameworks are required.

The goal was to implement the core functionality ourselves while using Java's built-in APIs for graphics, input, timing, collections, and application structure.

---

## Dependency Substitutions

| Normally Used                        | Instead Used in PathForge    |
| ------------------------------------ | ---------------------------- |
| Game engine such as Unity/LibGDX     | Java Swing + AWT             |
| External graphics library            | `java.awt.Graphics`          |
| GUI framework                        | `javax.swing.JPanel`         |
| Game loop library                    | `javax.swing.Timer`          |
| Input handling library               | `java.awt.event.KeyListener` |
| External collection library          | `java.util.List`             |
| External pathfinding library         | Custom A* implementation     |
| External node/data structure library | Custom `Node` class          |
| External windowing library           | `javax.swing.JFrame`         |
| External color/graphics utilities    | `java.awt.Color`             |
| External font/rendering utilities    | `java.awt.Font`              |
| External build system                | JDK `javac` compiler         |
| External runtime                     | Java Virtual Machine         |
| External testing framework           | Simple Java test classes     |
| External configuration system        | Java source configuration    |
| External game-state framework        | Java classes and fields      |

---

## Java Standard Library APIs Used

### 1. Swing

PathForge uses Java Swing for the game interface.

```java
import javax.swing.JPanel;
import javax.swing.Timer;
```

`JPanel` provides the surface on which the dungeon, player, enemy, key, exit, and other game elements are drawn.

`Timer` provides the repeating game-update mechanism.

---

### 2. AWT Graphics

The game uses Java AWT for drawing.

```java
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
```

These APIs are used to:

* Draw dungeon tiles
* Draw the player
* Draw the enemy
* Draw the key
* Draw the exit
* Draw the A* path
* Display game information
* Display Game Over and Victory screens

No external graphics library is required.

---

### 3. Keyboard Input

Keyboard controls are implemented using Java's built-in event system.

```java
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
```

These APIs allow the player to control the character using:

* W / Up
* A / Left
* S / Down
* D / Right

---

### 4. Collections

The A* algorithm uses Java's standard collection functionality.

```java
import java.util.List;
```

The calculated path is represented as a list of nodes.

No external collections library is required.

---

## Custom Implementations

Some functionality that could normally be provided by third-party libraries was implemented directly in PathForge.

### A* Pathfinding

Instead of using an external AI or pathfinding package, PathForge implements the A* algorithm directly.

The dungeon is represented as a grid.

Each walkable tile is treated as a node.

A* calculates:

```text
f(n) = g(n) + h(n)
```

where:

* `g(n)` = cost from the starting node
* `h(n)` = estimated cost to the destination
* `f(n)` = total estimated cost

The enemy uses the resulting path to move toward the player.

---

### Collision Detection

Collision detection is implemented directly using Java arithmetic and grid coordinates.

The game checks whether:

* The player is trying to move through a wall.
* The player touches the enemy.
* The player reaches the key.
* The player reaches the exit.

No physics or collision-detection library is used.

---

### Game Loop

Instead of using a game engine's update loop, the project uses:

```java
javax.swing.Timer
```

The timer repeatedly calls the game's update logic.

The update cycle handles:

1. Player movement
2. A* path calculation
3. Enemy movement
4. Collision detection
5. Key collection
6. Exit detection
7. Score updates
8. Screen repainting

---

### Rendering

The game renders its graphics directly through:

```java
java.awt.Graphics
```

The dungeon is represented as a two-dimensional character array.

For example:

```text
####################
#..................#
#..####............#
#..................#
####################
```

`#` represents a wall and `.` represents a walkable tile.

Each character is converted into a graphical tile during rendering.

---

## No Runtime Dependencies

PathForge does not require:

* Maven dependencies
* Gradle dependencies
* External JAR files
* Game engines
* Graphics libraries
* Pathfinding libraries
* Networking libraries
* Third-party frameworks

The project can be compiled directly using the JDK:

```bash
javac -d bin src/pathforge/*.java
```

and executed using:

```bash
java -cp bin pathforge.Main
```

---

## Development Tools

The project was developed using standard Java development tools.

The IDE is used only as a development environment.

The final application does not depend on the IDE.

The application runs using the Java Development Kit and Java Virtual Machine.

---

## Zero-Dependency Verification

The source code imports only Java platform APIs and project-local classes.

Examples:

```java
javax.swing.*
java.awt.*
java.awt.event.*
java.util.*
```

There are no imports from third-party packages.

The project contains no Maven `pom.xml` and no external runtime dependency configuration.

---

## Why This Matters

A typical game project might rely on a game engine for rendering, input, timing, collision detection, and other functionality.

PathForge instead uses Java's standard library for these responsibilities and implements the core game mechanics directly.

This demonstrates how much functionality can be achieved using only the capabilities already provided by the JDK.
