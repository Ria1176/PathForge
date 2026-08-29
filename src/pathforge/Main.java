package pathforge;

import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {

        JFrame window = new JFrame("PathForge - Dungeon AI");

        GamePanel gamePanel = new GamePanel();

        window.add(gamePanel);

        window.setSize(800, 450);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setResizable(false);

        window.setVisible(true);
    }
}