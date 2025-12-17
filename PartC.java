import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JComponent;
public class PartC {
    public static void draw(Graphics g) {
        int width = 400;
        int height = 400;
        int centerX = width / 2;
        int centerY = height / 2;
        int steps = 1000;
        double scale = 150.0;
        double thetaStep = 2 * Math.PI / steps;
        double theta = 0;
        double r = Math.cos(2 * theta);
        int prevX = centerX + (int)(scale * r * Math.cos(theta));
        int prevY = centerY - (int)(scale * r * Math.sin(theta));
        for (int i = 1; i <= steps; i++) {
            theta = i * thetaStep;
            r = Math.cos(2 * theta);
            int x = centerX + (int)(scale * r * Math.cos(theta));
            int y = centerY - (int)(scale * r * Math.sin(theta));
            g.drawLine(prevX, prevY, x, y);

            prevX = x;
            prevY = y;
        }
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("Four-Leaved Rose");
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