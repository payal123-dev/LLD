package Dispatcher;

import ElevatorManager.ElevatorController;
import Scheduler.ElevatorScheduler;
import enums.ElevatorDirection;

public class ExternalDispatcher {

    ElevatorScheduler elevatorScheduler;
    public ExternalDispatcher(ElevatorScheduler elevatorScheduler) {
        this.elevatorScheduler = elevatorScheduler;
    }

    public void submitExternalRequest(int floorRequest, ElevatorDirection elevatorDirection) {
        ElevatorController elevatorController=elevatorScheduler.assignElevatorCar(floorRequest,elevatorDirection);
        elevatorController.submitRequest(floorRequest);
    }
}
