package pathforge;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;

public class GamePanel extends JPanel implements KeyListener {

    private static final int TILE_SIZE = 40;

    // =========================
    // THREE DUNGEON MAPS
    // =========================

    private final char[][][] levels = {

        // LEVEL 1
        {
            "####################".toCharArray(),
            "#..................#".toCharArray(),
            "#..####............#".toCharArray(),
            "#..#...............#".toCharArray(),
            "#..#.......#####...#".toCharArray(),
            "#..........#.......#".toCharArray(),
            "#..........#.......#".toCharArray(),
            "#..........#####...#".toCharArray(),
            "#..................#".toCharArray(),
            "####################".toCharArray()
        },

        // LEVEL 2
        {
            "####################".toCharArray(),
            "#..................#".toCharArray(),
            "#..#####...........#".toCharArray(),
            "#......#...........#".toCharArray(),
            "#......#..#####....#".toCharArray(),
            "#.........#........#".toCharArray(),
            "#.........#........#".toCharArray(),
            "#....###########...#".toCharArray(),
            "#..................#".toCharArray(),
            "####################".toCharArray()
        },

        // LEVEL 3
        {
            "####################".toCharArray(),
            "#..................#".toCharArray(),
            "#..#####...........#".toCharArray(),
            "#..#...#...........#".toCharArray(),
            "#..#...#####.......#".toCharArray(),
            "#......#...........#".toCharArray(),
            "#..#####.....####..#".toCharArray(),
            "#.............#....#".toCharArray(),
            "#..................#".toCharArray(),
            "####################".toCharArray()
        }
    };

    // Current map
    private char[][] dungeon;

    // Current level
    private int level = 1;

    // Player position
    private double playerX;
    private double playerY;

    // Enemy position
    private double enemyX;
    private double enemyY;

    // Key position
    private int keyRow;
    private int keyCol;

    // Exit position
    private int exitRow;
    private int exitCol;

    // Has player collected the key?
    private boolean hasKey = false;

    // Player movement
    private int playerDX = 0;
    private int playerDY = 0;

    // A* path
    private List<Node> enemyPath;

    private PathFinder pathFinder;
    private Timer gameTimer;

    // Game state
    private boolean gameOver = false;
    private boolean gameWon = false;

    // Score
    private int score = 0;

    // Lives
    private int lives = 3;

    // Speeds
    private double playerSpeed = 3.5;
    private double enemySpeed = 3.0;

    public GamePanel() {

        loadLevel(0);

        setPreferredSize(new Dimension(
                dungeon[0].length * TILE_SIZE,
                dungeon.length * TILE_SIZE
        ));

        setFocusable(true);
        addKeyListener(this);

        gameTimer = new Timer(16, e -> updateGame());
        gameTimer.start();
    }

    // =========================
    // LOAD LEVEL
    // =========================

    private void loadLevel(int levelIndex) {

        dungeon = levels[levelIndex];

        pathFinder = new PathFinder(dungeon);

        // Player starts at top-left
        playerX = 1 * TILE_SIZE;
        playerY = 1 * TILE_SIZE;

        // Enemy starts at bottom-right
        enemyX = 18 * TILE_SIZE;
        enemyY = 8 * TILE_SIZE;

        hasKey = false;

        // -------------------------
        // KEY AND EXIT LOCATIONS
        // -------------------------

        if (levelIndex == 0) {

            keyRow = 3;
            keyCol = 6;

            exitRow = 8;
            exitCol = 17;
        }

        else if (levelIndex == 1) {

            keyRow = 6;
            keyCol = 15;

            exitRow = 1;
            exitCol = 17;
        }

        else {

            keyRow = 5;
            keyCol = 12;

            exitRow = 8;
            exitCol = 17;
        }

        enemyPath = null;
    }

    // =========================
    // DRAW GAME
    // =========================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // =========================
        // DRAW DUNGEON
        // =========================

        for (int row = 0; row < dungeon.length; row++) {

            for (int col = 0; col < dungeon[row].length; col++) {

                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                if (dungeon[row][col] == '#') {
                    g.setColor(Color.DARK_GRAY);
                }
                else {
                    g.setColor(Color.LIGHT_GRAY);
                }

                g.fillRect(
                        x,
                        y,
                        TILE_SIZE,
                        TILE_SIZE
                );

                g.setColor(Color.GRAY);

                g.drawRect(
                        x,
                        y,
                        TILE_SIZE,
                        TILE_SIZE
                );
            }
        }

        // =========================
        // DRAW A* PATH
        // LEVEL 1 ONLY
        // =========================

        if (level == 1 &&
                enemyPath != null &&
                !gameOver &&
                !gameWon) {

            g.setColor(new Color(255, 215, 0));

            for (Node node : enemyPath) {

                int x = node.col * TILE_SIZE;
                int y = node.row * TILE_SIZE;

                g.fillOval(
                        x + 17,
                        y + 17,
                        6,
                        6
                );
            }
        }

        // =========================
        // DRAW KEY
        // =========================

        if (!hasKey && !gameWon) {

            int keyX = keyCol * TILE_SIZE;
            int keyY = keyRow * TILE_SIZE;

            g.setColor(Color.YELLOW);

            g.fillOval(
                    keyX + 13,
                    keyY + 10,
                    14,
                    14
            );

            g.fillRect(
                    keyX + 23,
                    keyY + 15,
                    10,
                    5
            );

            g.fillRect(
                    keyX + 29,
                    keyY + 15,
                    4,
                    9
            );
        }

        // =========================
        // DRAW EXIT
        // =========================

        int exitX = exitCol * TILE_SIZE;
        int exitY = exitRow * TILE_SIZE;

        if (hasKey) {
            g.setColor(Color.GREEN);
        }
        else {
            g.setColor(Color.RED);
        }

        g.fillRect(
                exitX + 8,
                exitY + 5,
                TILE_SIZE - 16,
                TILE_SIZE - 5
        );

        g.setColor(Color.BLACK);

        g.fillOval(
                exitX + 25,
                exitY + 20,
                5,
                5
        );

        // =========================
        // DRAW PLAYER
        // =========================

        g.setColor(Color.BLUE);

        g.fillOval(
                (int) playerX + 5,
                (int) playerY + 5,
                TILE_SIZE - 10,
                TILE_SIZE - 10
        );

        // =========================
        // DRAW ENEMY
        // =========================

        g.setColor(Color.RED);

        g.fillOval(
                (int) enemyX + 5,
                (int) enemyY + 5,
                TILE_SIZE - 10,
                TILE_SIZE - 10
        );

        // =========================
        // GAME INFORMATION
        // =========================

        g.setColor(Color.BLACK);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        g.drawString(
                "Score: " + score,
                10,
                22
        );

        g.drawString(
                "Level: " + level,
                130,
                22
        );

        g.drawString(
                "Lives: " + lives,
                245,
                22
        );

        // Key status

        if (hasKey) {

            g.setColor(Color.GREEN);

            g.drawString(
                    "KEY FOUND!",
                    340,
                    22
            );
        }

        // =========================
        // GAME OVER
        // =========================

        if (gameOver && !gameWon) {

            g.setColor(
                    new Color(0, 0, 0, 190)
            );

            g.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );

            g.setColor(Color.RED);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            50
                    )
            );

            String message = "GAME OVER";

            int width =
                    g.getFontMetrics()
                     .stringWidth(message);

            g.drawString(
                    message,
                    (getWidth() - width) / 2,
                    getHeight() / 2
            );

            g.setColor(Color.WHITE);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            20
                    )
            );

            g.drawString(
                    "Final Score: " + score,
                    310,
                    getHeight() / 2 + 45
            );

            g.drawString(
                    "Press R to restart",
                    305,
                    getHeight() / 2 + 80
            );
        }

        // =========================
        // VICTORY
        // =========================

        if (gameWon) {

            g.setColor(
                    new Color(0, 0, 0, 190)
            );

            g.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );

            g.setColor(Color.GREEN);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            45
                    )
            );

            String message = "YOU ESCAPED!";

            int width =
                    g.getFontMetrics()
                     .stringWidth(message);

            g.drawString(
                    message,
                    (getWidth() - width) / 2,
                    getHeight() / 2
            );

            g.setColor(Color.WHITE);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            20
                    )
            );

            g.drawString(
                    "Final Score: " + score,
                    310,
                    getHeight() / 2 + 45
            );

            g.drawString(
                    "Press R to play again",
                    285,
                    getHeight() / 2 + 80
            );
        }
    }

    // =========================
    // GAME UPDATE
    // =========================

    private void updateGame() {

        if (gameOver || gameWon) {

            repaint();

            return;
        }

        movePlayer();

        updateEnemyPath();

        moveEnemy();

        checkEnemyCollision();

        checkKeyCollection();

        checkExit();

        // Score increases while surviving
        score++;

        repaint();
    }

    // =========================
    // PLAYER MOVEMENT
    // =========================

    private void movePlayer() {

        if (playerDX == 0 &&
                playerDY == 0) {

            return;
        }

        double newX =
                playerX +
                playerDX * playerSpeed;

        double newY =
                playerY +
                playerDY * playerSpeed;

        if (canMoveTo(newX, newY)) {

            playerX = newX;
            playerY = newY;
        }
    }

    // =========================
    // A* PATH
    // =========================

    private void updateEnemyPath() {

        int enemyCol =
                (int) Math.round(
                        enemyX / TILE_SIZE
                );

        int enemyRow =
                (int) Math.round(
                        enemyY / TILE_SIZE
                );

        int playerCol =
                (int) Math.round(
                        playerX / TILE_SIZE
                );

        int playerRow =
                (int) Math.round(
                        playerY / TILE_SIZE
                );

        enemyPath =
                pathFinder.findPath(
                        enemyRow,
                        enemyCol,
                        playerRow,
                        playerCol
                );
    }

    // =========================
    // ENEMY MOVEMENT
    // =========================

    private void moveEnemy() {

        if (enemyPath == null ||
                enemyPath.size() < 2) {

            return;
        }

        Node nextNode =
                enemyPath.get(1);

        double targetX =
                nextNode.col * TILE_SIZE;

        double targetY =
                nextNode.row * TILE_SIZE;

        double dx =
                targetX - enemyX;

        double dy =
                targetY - enemyY;

        double distance =
                Math.sqrt(
                        dx * dx +
                        dy * dy
                );

        if (distance <= enemySpeed) {

            enemyX = targetX;
            enemyY = targetY;

        }
        else {

            enemyX +=
                    (dx / distance)
                    * enemySpeed;

            enemyY +=
                    (dy / distance)
                    * enemySpeed;
        }
    }

    // =========================
    // ENEMY COLLISION
    // =========================

    private void checkEnemyCollision() {

        double dx =
                playerX - enemyX;

        double dy =
                playerY - enemyY;

        double distance =
                Math.sqrt(
                        dx * dx +
                        dy * dy
                );

        if (distance < 28) {

            lives--;

            if (lives <= 0) {

                gameOver = true;

                gameTimer.stop();

                return;
            }

            // Reset player and enemy
            playerX = 1 * TILE_SIZE;
            playerY = 1 * TILE_SIZE;

            enemyX = 18 * TILE_SIZE;
            enemyY = 8 * TILE_SIZE;

            playerDX = 0;
            playerDY = 0;
        }
    }

    // =========================
    // KEY COLLECTION
    // =========================

    private void checkKeyCollection() {

        if (hasKey) {
            return;
        }

        double keyX =
                keyCol * TILE_SIZE;

        double keyY =
                keyRow * TILE_SIZE;

        double dx =
                playerX - keyX;

        double dy =
                playerY - keyY;

        double distance =
                Math.sqrt(
                        dx * dx +
                        dy * dy
                );

        if (distance < 25) {

            hasKey = true;

            score += 500;
        }
    }

    // =========================
    // EXIT
    // =========================

    private void checkExit() {

        if (!hasKey) {
            return;
        }

        double exitX =
                exitCol * TILE_SIZE;

        double exitY =
                exitRow * TILE_SIZE;

        double dx =
                playerX - exitX;

        double dy =
                playerY - exitY;

        double distance =
                Math.sqrt(
                        dx * dx +
                        dy * dy
                );

        if (distance < 25) {

            score += 1000;

            if (level < 3) {

                level++;

                // Increase difficulty
                enemySpeed += 0.15;

                loadLevel(level - 1);
            }
            else {

                gameWon = true;

                gameTimer.stop();
            }
        }
    }

    // =========================
    // WALL COLLISION
    // =========================

    private boolean canMoveTo(
            double x,
            double y) {

        int left =
                (int) x + 6;

        int right =
                (int) x + TILE_SIZE - 6;

        int top =
                (int) y + 6;

        int bottom =
                (int) y + TILE_SIZE - 6;

        return isWalkablePixel(
                left,
                top
        )
        &&
        isWalkablePixel(
                right,
                top
        )
        &&
        isWalkablePixel(
                left,
                bottom
        )
        &&
        isWalkablePixel(
                right,
                bottom
        );
    }

    private boolean isWalkablePixel(
            int x,
            int y) {

        int col =
                x / TILE_SIZE;

        int row =
                y / TILE_SIZE;

        if (row < 0 ||
                row >= dungeon.length ||
                col < 0 ||
                col >= dungeon[0].length) {

            return false;
        }

        return dungeon[row][col] != '#';
    }

    // =========================
    // KEYBOARD
    // =========================

    @Override
    public void keyPressed(KeyEvent e) {

        if ((gameOver || gameWon) &&
                e.getKeyCode() == KeyEvent.VK_R) {

            restartGame();

            return;
        }

        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:

                playerDX = 0;
                playerDY = -1;

                break;

            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:

                playerDX = 0;
                playerDY = 1;

                break;

            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:

                playerDX = -1;
                playerDY = 0;

                break;

            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:

                playerDX = 1;
                playerDY = 0;

                break;

            default:
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:

                playerDX = 0;
                playerDY = 0;

                break;

            default:
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    // =========================
    // RESTART
    // =========================

    private void restartGame() {

        level = 1;

        score = 0;

        lives = 3;

        playerSpeed = 3.5;

        enemySpeed = 3.0;

        playerDX = 0;
        playerDY = 0;

        gameOver = false;
        gameWon = false;

        loadLevel(0);

        gameTimer.start();

        requestFocusInWindow();

        repaint();
    }
}