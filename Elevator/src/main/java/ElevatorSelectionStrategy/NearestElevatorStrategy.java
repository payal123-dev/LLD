package ElevatorSelectionStrategy;

import ElevatorManager.ElevatorController;
import enums.ElevatorDirection;

import java.util.List;

public class NearestElevatorStrategy implements ElevatorSelectionStrategy{
    @Override
    public ElevatorController selectElevator(List<ElevatorController> elevatorControllerList, int requestFloor, ElevatorDirection elevatorDirection) {

        int min_distance=Integer.MAX_VALUE;
        ElevatorController best=null;
        for(ElevatorController elevatorController:elevatorControllerList)
        {
            int nextStoppage=elevatorController.getElevatorCar().getNextFloorStoppage();
            ElevatorDirection elevatorDirectionCar=elevatorController.getElevatorCar().getElevatorDirection();
            boolean sameDirectionRequest=(elevatorDirection==elevatorDirectionCar &&
                    (elevatorDirectionCar==ElevatorDirection.UP && requestFloor>=nextStoppage) || (elevatorDirectionCar==ElevatorDirection.DOWN && requestFloor<=nextStoppage));

            int dist=Math.abs(requestFloor-nextStoppage);
            if(sameDirectionRequest && dist<min_distance)
            {
                min_distance=dist;
                best=elevatorController;
            }
        }

        if(best==null)
        {
            for (ElevatorController controller : elevatorControllerList) {
                if(controller.getElevatorCar().getElevatorDirection() == ElevatorDirection.IDLE) {
                    best = controller;
                     break;
                     }
                }
        }

        if(best==null)
        {
            best=elevatorControllerList.get(0);
        }
        return best;
    }
}
