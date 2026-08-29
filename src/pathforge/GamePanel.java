package pathforge;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class GamePanel extends JPanel {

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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int row = 0; row < dungeon.length; row++) {

            for (int col = 0; col < dungeon[row].length; col++) {

                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                if (dungeon[row][col] == '#') {
                    g.setColor(Color.DARK_GRAY);
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                } 
                else {
                    g.setColor(Color.LIGHT_GRAY);
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }

                g.setColor(Color.BLACK);
                g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
            }
        }
    }
}