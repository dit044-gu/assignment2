/**
 * Controller: translates what the user asked for (the view's units, 0-100 %)
 * into calls on the model (0.0-1.0). It holds no state and no rules.
 */
public class CarController implements CarCommands {
    private final Simulation simulation;

    public CarController(Simulation simulation) {
        this.simulation = simulation;
    }

    @Override
    public void gas(int percent) {
        simulation.gas(percent / 100.0);
    }

    @Override
    public void brake(int percent) {
        simulation.brake(percent / 100.0);
    }

    @Override
    public void turnLeft() {
        simulation.turnLeft();
    }

    @Override
    public void turnRight() {
        simulation.turnRight();
    }

    @Override
    public void turboOn() {
        simulation.turboOn();
    }

    @Override
    public void turboOff() {
        simulation.turboOff();
    }

    @Override
    public void startAll() {
        simulation.startAll();
    }

    @Override
    public void stopAll() {
        simulation.stopAll();
    }
}
