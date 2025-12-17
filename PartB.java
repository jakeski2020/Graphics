import java.awt.Color;
import java.awt.Graphics;
import javax.swing.*;
public class PartB {
    public static final int TILE_SIZE = 100;
    public static final int GRID_SIZE = 4;
    public static void draw(Graphics g) {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {

                Color tileColor = getTileColor(row, col);
                drawTile(g, row, col, tileColor);
            }
        }
    }
    private static Color getTileColor(int row, int col) {
        if ((row + col) % 2 == 0) {
            return Color.BLUE;
        } else {
            return Color.RED;
        }
    }
    private static void drawTile(Graphics g, int row, int col, Color color) {
        int x = col * TILE_SIZE;
        int y = row * TILE_SIZE;

        g.setColor(color);
        g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("Alternating Tiles");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JComponent component = new JComponent() {
            public void paintComponent(Graphics g) {
                draw(g);
            }
        };
        frame.add(component);
        frame.setVisible(true);
    }
}
