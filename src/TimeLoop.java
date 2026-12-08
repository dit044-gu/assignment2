import javax.swing.*;
import java.util.List;

//This handles with timer
public class TimeLoop {
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
        /* Each step, the TimerListener moves all cars in the list and tells the
         * view to update its images.
         */
        //     The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    private final Timer timer = new Timer(delay, _ -> tick());
    private final List<Car> cars;
    private final int width;
    private final int height;

    public TimeLoop(List<Car> cars, int width, int height) {
        this.cars = cars;
        this.width = width;
        this.height = height;
    }


    public void startTimer() {
        this.timer.start();
    }


    public void tick() {

        for (Car car : cars) {
            car.move();
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            if (x > width - 200 || y > height - 150 || x < 0 || y < 0) {
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                int newX = Math.clamp(x, 0, width - 200);
                int newY = Math.clamp(y, 0, height - 150);
                car.setPosition(newX, newY);
                car.startEngine();
            }
        }
    }
}
