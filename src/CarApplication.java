import java.awt.Dimension;
import java.util.List;

// Application: creates the parts and connects them. The only place that knows all of them.
void main() {
    // model
    WorldBounds bounds = new WorldBounds(700, 500);
    Simulation simulation = new Simulation(bounds, 10);

    Car volvo = new Volvo240();
    volvo.setPosition(0, 0);
    simulation.addCar(volvo);

    Car saab = new Saab95();
    saab.setPosition(80, 100);
    simulation.addCar(saab);

    // controller and view
    CarCommands controller = new CarController(simulation);
    DrawPanel drawPanel = new DrawPanel(CarView.X, CarView.Y - 240, new SpriteLoader());
    simulation.addObserver(drawPanel);
    CarView view = new CarView("CarSim 1.0", controller, drawPanel);

    // add / remove cars: only new classes, connected here
    CarFactory volvoFactory = new Volvo240Factory();
    CarFactory saabFactory = new Saab95Factory();
    List<CarFactory> factories = List.of(
            new RandomCarFactory(List.of(volvoFactory, saabFactory)), volvoFactory, saabFactory);
    FleetPanel fleetPanel = new FleetPanel(new FleetController(simulation), factories, simulation.getMaxCars(), CarView.X);
    simulation.addObserver(fleetPanel);
    view.setPreferredSize(new Dimension(CarView.X, CarView.Y + 50));
    view.add(fleetPanel);
    view.pack();
    view.setLocationRelativeTo(null);

    // clock
    new SimulationTimer(simulation, 50).start();
}
