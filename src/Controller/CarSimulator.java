package Controller;

import Model.Vehicle;

import java.util.ArrayList;

import java.util.List;

 //--------------------------------------------------------------------
public class CarSimulator {

//--------------------------------------------------------------------
            // FIELDS
    private List<Vehicle> cars;
    private BoundaryChecker boundaryChecker;

//--------------------------------------------------------------------
            // CONSTRUCTORS:

    public CarSimulator(BoundaryChecker boundaryChecker) {
        this.cars = new ArrayList<>();
        this.boundaryChecker = boundaryChecker;
    }


    //--------------------------------------------------------------------
     // ADDING VEHICLES:

    public void addVehicle(Vehicle vehicle) {
        cars.add(vehicle);
    }

    //--------------------------------------------------------------------
     // METHODS FOR SIMULATION OF THE CARS:

    public void gas(double amount) {
        for (Vehicle car : cars) {
        car.gas(amount);
        }
    }

    public void brake(double amount) {
        for (Vehicle car : cars) {
        car.brake(amount);
        }
    }

    public void startAllCars() {
        for (Vehicle car : cars) {
        car.startEngine();
        }
    }

    public void stopAllCars() {
        for (Vehicle car : cars) {
        car.stopEngine();
        }
    }

    public void turnLeft() {
        for (Vehicle car : cars) {
        car.turnLeft();
        }
    }

    public void turnRight() {
        for (Vehicle car : cars) {
        car.turnRight();
        }
    }

    //--------------------------------------------------------------------
     // METHOD FOR Boundary checking and collision response
    public void update(Bounds bounds) {
        for (Vehicle car : cars) {
            car.move();
        }
    }


}