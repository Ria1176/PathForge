package pathforge;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;

public class GamePanel extends JPanel implements KeyListener {

    private final int TILE_SIZE = 40;

    private final char[][] dungeon = {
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
    };

    // Player position
    private int playerRow = 1;
    private int playerCol = 1;

    // Enemy position
    private int enemyRow = 8;
    private int enemyCol = 18;

    // A* path
    private List<Node> enemyPath;

    // PathFinder
    private final PathFinder pathFinder;

    // Timer for continuous enemy movement
    private final Timer enemyTimer;
    private boolean gameOver = false;

    public GamePanel() {

        pathFinder = new PathFinder(dungeon);

        setPreferredSize(new Dimension(
                dungeon[0].length * TILE_SIZE,
                dungeon.length * TILE_SIZE
        ));

        setFocusable(true);
        addKeyListener(this);

        // Enemy moves every 300 milliseconds
        enemyTimer = new Timer(300, e -> updateEnemy());

        // Start enemy movement
        enemyTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Draw dungeon
        for (int row = 0; row < dungeon.length; row++) {

            for (int col = 0; col < dungeon[row].length; col++) {

                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                if (dungeon[row][col] == '#') {
                    g.setColor(Color.DARK_GRAY);
                } else {
                    g.setColor(Color.LIGHT_GRAY);
                }

                g.fillRect(x, y, TILE_SIZE, TILE_SIZE);

                // Grid border
                g.setColor(Color.GRAY);
                g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
            }
        }

        // Draw A* path
        if (enemyPath != null) {

            g.setColor(new Color(255, 215, 0));

            for (Node node : enemyPath) {

                int x = node.col * TILE_SIZE;
                int y = node.row * TILE_SIZE;

                g.fillRect(
                        x + 12,
                        y + 12,
                        TILE_SIZE - 24,
                        TILE_SIZE - 24
                );
            }
        }

        // Draw player
        int playerX = playerCol * TILE_SIZE;
        int playerY = playerRow * TILE_SIZE;

        g.setColor(Color.BLUE);

        g.fillOval(
                playerX + 5,
                playerY + 5,
                TILE_SIZE - 10,
                TILE_SIZE - 10
        );

        // Draw enemy
        int enemyX = enemyCol * TILE_SIZE;
        int enemyY = enemyRow * TILE_SIZE;

        g.setColor(Color.RED);

        g.fillOval(
                enemyX + 5,
                enemyY + 5,
                TILE_SIZE - 10,
                TILE_SIZE - 10
        );
        
        if (gameOver) {

            g.setColor(Color.BLACK);

            g.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );

            g.setColor(Color.RED);

            g.setFont(g.getFont().deriveFont(40f));

            String message = "GAME OVER";

            int textWidth = g.getFontMetrics().stringWidth(message);

            g.drawString(
                    message,
                    (getWidth() - textWidth) / 2,
                    getHeight() / 2
            );
        }
    }

    private void updateEnemy() {

        if (gameOver) {
            return;
        }

        enemyPath = pathFinder.findPath(
                enemyRow,
                enemyCol,
                playerRow,
                playerCol
        );

        if (enemyPath != null && enemyPath.size() > 1) {

            Node nextNode = enemyPath.get(1);

            enemyRow = nextNode.row;
            enemyCol = nextNode.col;
        }

        // Check if enemy caught the player
        if (enemyRow == playerRow && enemyCol == playerCol) {

            gameOver = true;
            enemyTimer.stop();
        }

        repaint();
    }
    private boolean canMove(int row, int col) {

        if (row < 0 || row >= dungeon.length ||
                col < 0 || col >= dungeon[0].length) {

            return false;
        }

        return dungeon[row][col] != '#';
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int newRow = playerRow;
        int newCol = playerCol;

        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
                newRow--;
                break;

            case KeyEvent.VK_DOWN:
                newRow++;
                break;

            case KeyEvent.VK_LEFT:
                newCol--;
                break;

            case KeyEvent.VK_RIGHT:
                newCol++;
                break;

            default:
                return;
        }

        if (canMove(newRow, newCol)) {

            playerRow = newRow;
            playerCol = newCol;

            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}