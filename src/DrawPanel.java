import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;


// This panel represents the animated part of the view with the car images.
// It observes the cars and repaints when one of them moves.

public class DrawPanel extends JPanel implements CarObserver {
    private final ArrayList<Car> cars;

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y, ArrayList<Car> cars) {
        this.cars = cars;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        for (Car car : cars) {
            car.addObserver(this);
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : cars) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            g.drawImage(car.getImage(), x, y, 200,150, null);
        } // see javadoc for more info on the parameters
    }

    @Override
    public void update() {
        repaint();
    }
}