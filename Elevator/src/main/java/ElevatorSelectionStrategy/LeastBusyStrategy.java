package ElevatorSelectionStrategy;

import ElevatorManager.ElevatorController;
import enums.ElevatorDirection;

import java.util.List;

public class LeastBusyStrategy implements ElevatorSelectionStrategy {
    @Override
    public ElevatorController selectElevator(List<ElevatorController> elevatorControllerList, int requestFloor, ElevatorDirection elevatorDirection) {
        ElevatorController best=null;
        int minLoad=Integer.MAX_VALUE;

        for(ElevatorController elevatorController:elevatorControllerList)
        {
            int load=elevatorController.getUpMinPQ().size()+elevatorController.getDownMaxPQ().size();
            if(load<minLoad)
            {
                minLoad=load;
                best=elevatorController;
            }
        }

        return best;
    }
}
