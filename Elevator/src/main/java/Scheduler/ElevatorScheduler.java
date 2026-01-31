package Scheduler;

import ElevatorManager.ElevatorController;
import ElevatorSelectionStrategy.ElevatorSelectionStrategy;
import enums.ElevatorDirection;

import java.util.List;

public class ElevatorScheduler {
    private final List<ElevatorController> controllers;
    private ElevatorSelectionStrategy elevatorSelectionStrategy;

    public ElevatorScheduler(List<ElevatorController> controllers, ElevatorSelectionStrategy elevatorSelectionStrategy) {
        this.controllers = controllers;
        this.elevatorSelectionStrategy = elevatorSelectionStrategy;
    }

    public ElevatorController assignElevatorCar(int requestfloor, ElevatorDirection elevatorDirectionRequest)
    {
        return elevatorSelectionStrategy.selectElevator(controllers,requestfloor,elevatorDirectionRequest);
    }
}
