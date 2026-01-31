package org.example;

import Dispatcher.ExternalDispatcher;
import ElevatorManager.ElevatorController;
import ElevatorSelectionStrategy.NearestElevatorStrategy;
import Entity.ElevatorCar;
import Entity.InternalButton;
import Scheduler.ElevatorScheduler;

import java.util.Arrays;
import java.util.Locale;

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        // 1. Create elevator cars and their controllers
        ElevatorCar car1 = new ElevatorCar(1);
        ElevatorController controller1 = new ElevatorController(car1);

        ElevatorCar car2 = new ElevatorCar(2);
        ElevatorController controller2 = new ElevatorController(car2);

        InternalButton internalButton_for_elevator1 = new InternalButton(controller1);
        InternalButton internalButton_for_elevator2 = new InternalButton(controller2);

        ElevatorScheduler elevatorScheduler = new ElevatorScheduler(
                Arrays.asList(controller1, controller2),
                new NearestElevatorStrategy()
        );

        ExternalDispatcher externalDispatcher=new ExternalDispatcher(elevatorScheduler);
        Building building=new Building(10,externalDispatcher);

        new Thread(controller1, "Elevator-1").start();
        new Thread(controller2, "Elevator-2").start();

        building.getFloor(3).pressUpButton();
        Thread.sleep(15);
        building.getFloor(6).pressDownButton();
        Thread.sleep(10);
        internalButton_for_elevator1.pressInternalButton(4);
        Thread.sleep(10);
        internalButton_for_elevator1.pressInternalButton(5);
        Thread.sleep(10);
        building.getFloor(1).pressDownButton();
        Thread.sleep(10);
        building.getFloor(2).pressUpButton();
        Thread.sleep(10);




    }
}