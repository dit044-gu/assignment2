import java.awt.Dimension;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import java.util.List;

/**
 * View: draws whatever cars the model currently has. It is told about changes by the
 * model (Observer pattern) and keeps no positions of its own.
 */
public class DrawPanel extends JPanel implements SimulationObserver {
    private final SpriteLoader sprites;
    private List<Drawable> cars = List.of();

    public DrawPanel(int width, int height, SpriteLoader sprites) {
        this.sprites = sprites;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.green);
    }

    @Override
    public void update(List<Drawable> cars) {
        this.cars = cars;
        repaint();
    }

    // Called by Swing each time the panel repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Drawable car : cars) {
            BufferedImage image = sprites.imageFor(car.getModelName());
            int x = (int) Math.round(car.getX());
            // the model's y axis points up, the screen's points down
            int y = getHeight() - image.getHeight() - (int) Math.round(car.getY());
            g.drawImage(image, x, y, null);
        }
    }
}
