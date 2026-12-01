import Controller.CarController;
import Model.Saab95;
import Model.Vehicle;
import Model.Volvo240;
import View.CarView;

void main() {
    // This class starts the program and it needs car controller class,View.CarView,
    //It prepares the different objects needed and starts it.
    CarController cc = new CarController();//CarApplication needs a controller to manage the actions of the cars.
    //that's why we are creating it//



    Vehicle volvo = new Volvo240();
    Vehicle saab = new Saab95();//CHANGE: I am creating a Saab

    volvo.setPosition(0, 0);
    saab.setPosition(0, 100);//CHANGE: I gave cars different positions

    cc.cars.add(volvo);
    cc.cars.add(saab);//CHANGE: I HAVE ADDED SAAB95 TO THE LIST
    //cc.cars.add-- means Access the field called ''cars'' inside the Controller.CarController object referenced by cc


    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    //The program needs a graphical window.
    // It will create a View.CarView object and give that object a reference to the controller.
    //View.CarView needs to draw the picture of that car.
    //View.CarView and Controller.CarController need to communicate between each other, so that when user presses a button(taken from View.CarView),the car need to move and do smth(taken from Controller.CarController)

    cc.startTimer();
    //starts the timer from Controller.CarController.
}