package pathforge;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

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
    
    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);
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
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                } else {
                    g.setColor(Color.LIGHT_GRAY);
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }

                g.setColor(Color.BLACK);
                g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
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
    }

    private void movePlayer(int rowChange, int colChange) {

        int newRow = playerRow + rowChange;
        int newCol = playerCol + colChange;

        // Check that the new position is inside the dungeon
        if (newRow < 0 || newRow >= dungeon.length ||
            newCol < 0 || newCol >= dungeon[0].length) {
            return;
        }

        // Don't allow movement through walls
        if (dungeon[newRow][newCol] == '#') {
            return;
        }

        playerRow = newRow;
        playerCol = newCol;

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
                movePlayer(-1, 0);
                break;

            case KeyEvent.VK_DOWN:
                movePlayer(1, 0);
                break;

            case KeyEvent.VK_LEFT:
                movePlayer(0, -1);
                break;

            case KeyEvent.VK_RIGHT:
                movePlayer(0, 1);
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }
}