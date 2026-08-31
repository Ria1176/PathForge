# PathForge

**PathForge** is a zero-dependency Java dungeon escape game where the player must explore a dungeon, collect a key, and reach the exit while avoiding an AI-controlled enemy.

The enemy uses the **A* (A-star) pathfinding algorithm** to find a shortest walkable path toward the player.

The project is built entirely using the **Java JDK standard library**, with no Maven, Gradle, or third-party runtime dependencies.

---

## 🎮 Gameplay

The player starts inside a dungeon and must:

1. Explore the dungeon.
2. Find and collect the 🔑 key.
3. Avoid the 🔴 enemy.
4. Reach the 🚪 exit after obtaining the key.
5. Progress through three different dungeon levels.
6. Survive long enough to escape the final level.

The player has **3 lives**. Each time the enemy catches the player, one life is lost.

---

## ✨ Features

* Three different dungeon maps
* AI-controlled enemy
* A* pathfinding algorithm
* Real-time player movement
* Wall collision detection
* Enemy-player collision detection
* Key collection system
* Locked and unlocked exit
* Three lives
* Score system
* Increasing enemy difficulty across levels
* Level progression
* Game Over screen
* Victory screen
* Keyboard controls
* A* path visualization in Level 1

---

## 🤖 A* Pathfinding

The enemy does not simply move directly toward the player.

Instead, PathForge represents the dungeon as a grid where:

* `#` represents a wall.
* `.` represents a walkable tile.
* Each walkable tile is treated as a node.
* The A* algorithm searches for an efficient path from the enemy to the player.

A* combines:

**g(n)** — cost from the starting position to the current position.

**h(n)** — estimated cost from the current position to the destination.

**f(n)** — total estimated cost:

```text
f(n) = g(n) + h(n)
```

The enemy repeatedly calculates a path toward the player's current position and follows that path.

In Level 1, the calculated path is displayed as yellow dots to make the AI behavior visible. In Levels 2 and 3, the path is hidden while the A* algorithm continues to control the enemy.

---

## 🗺️ Level System

PathForge contains three dungeon levels.

### Level 1

The A* path is visible to demonstrate the enemy's pathfinding.

The player must collect the key and reach the exit.

### Level 2

A new dungeon layout is loaded.

The A* path is hidden, making the game less visually cluttered.

The enemy becomes slightly faster.

### Level 3

A third dungeon layout is loaded.

The enemy is slightly faster again.

Collecting the key and reaching the exit completes the game.

---

## ❤️ Lives and Collision

The player starts with three lives.

If the player touches the enemy:

```text
Lives - 1
```

The player and enemy are repositioned.

When all three lives are lost, the game ends.

The player can press:

```text
R
```

to restart the game.

---

## 🎯 Scoring

The game awards points for completing objectives.

* Collecting the key: **+500**
* Reaching an exit: **+1000**
* Survival time also contributes to the score.

The final score is displayed when the player wins or loses.

---

## 🎮 Controls

| Key   | Action                          |
| ----- | ------------------------------- |
| W / ↑ | Move Up                         |
| S / ↓ | Move Down                       |
| A / ← | Move Left                       |
| D / → | Move Right                      |
| R     | Restart after Game Over/Victory |

---

## 🛠️ Technologies

* Java 21
* Java Swing
* Java AWT
* Java Collections Framework
* Java Timer
* Custom A* pathfinding implementation

No external libraries or frameworks are required.

---

## 📁 Project Structure

```text
PathForge/
│
├── src/
│   └── pathforge/
│       ├── Main.java
│       ├── GamePanel.java
│       ├── PathFinder.java
│       └── Node.java
│
├── README.md
├── STDLIB.md
└── .gitignore
```

---

## 🚫 Zero Dependencies

PathForge follows the Zero Dependency 2026 requirement.

The project does not use:

* Maven runtime dependencies
* Gradle dependencies
* Third-party Java libraries
* External game engines
* External graphics libraries
* External pathfinding libraries

The game uses only functionality provided by the Java Development Kit.

---

## 📦 Standard Library Usage

Examples of standard-library functionality used:

```text
javax.swing.JPanel
javax.swing.Timer
java.awt.Graphics
java.awt.Color
java.awt.Dimension
java.awt.Font
java.awt.event.KeyListener
java.awt.event.KeyEvent
java.util.List
```

The A* pathfinding algorithm is implemented directly in the project rather than using an external pathfinding package.

More details are documented in **STDLIB.md**.

---

## ▶️ Build and Run

### Requirements

* JDK 21 or compatible JDK

Check Java installation:

```bash
java --version
javac --version
```

### Compile

From the project root:

```bash
javac -d bin src/pathforge/*.java
```

### Run

```bash
java -cp bin pathforge.Main
```

No package installation or dependency download is required.

---

## 🧪 Testing

The project includes tests for the core A* pathfinding functionality.

Testing focuses on:

* Finding a path through walkable tiles
* Avoiding walls
* Handling different start and destination positions
* Handling unreachable destinations

---

## 💡 Why PathForge?

PathForge demonstrates that a complete interactive game can be built without relying on a game engine or third-party libraries.

Instead of using a ready-made game framework or pathfinding package, the project uses Java's standard GUI, graphics, event-handling, collection, and timing functionality while implementing the core game logic and A* algorithm directly.

This makes the implementation easy to inspect, reproduce, and understand.

---

## 🏆 Zero Dependency 2026

Built for **Zero Dependency 2026 — 72-Hour Hackathon**.

The project demonstrates:

* Standard-library engineering
* Algorithm implementation
* Game development fundamentals
* AI pathfinding
* Collision detection
* State management
* Level design
* Dependency-free development
