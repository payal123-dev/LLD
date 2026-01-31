package ElevatorSelectionStrategy;

import ElevatorManager.ElevatorController;
import enums.ElevatorDirection;

import java.util.List;

public interface ElevatorSelectionStrategy {

    public ElevatorController selectElevator(List<ElevatorController> elevatorControllerList, int requestFloor, ElevatorDirection elevatorDirection);


}
