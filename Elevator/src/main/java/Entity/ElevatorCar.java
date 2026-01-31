package Entity;

import enums.ElevatorDirection;

public class ElevatorCar {

    int elevatorId;
    int currentFloor;
    int nextFloorStoppage;
    ElevatorDirection elevatorDirection;
    Door door;

    public ElevatorCar(int elevatorId) {
        this.elevatorId = elevatorId;
        this.currentFloor = 0;
        this.elevatorDirection = ElevatorDirection.IDLE;
        this.door = new Door();
    }

    public void showDisplay()
    {
        System.out.println("Elevator "+ elevatorId+" currently at floor:"+ currentFloor +"going"+ elevatorDirection + "at floor:"+nextFloorStoppage);
    }

    public void moveElevator(int destinationFloor)
    {
        this.nextFloorStoppage=destinationFloor;
        if(this.currentFloor==destinationFloor)
        {
            door.openDoor(elevatorId);
            return;
        }

        int startFloor=this.currentFloor;
        door.closeDoor(elevatorId);
        if(nextFloorStoppage>=currentFloor)
        {
            elevatorDirection=ElevatorDirection.UP;
            showDisplay();
            for(int i=startFloor+1;i<=nextFloorStoppage;i++)
            {
                try
                {
                    Thread.sleep(5);
                }catch(Exception e)
                {

                }
                setCurrentFloor(i);
                showDisplay();
            }
        }
        else {
            elevatorDirection=ElevatorDirection.DOWN;
            showDisplay();
            for(int i=startFloor-1;i>=nextFloorStoppage;i--)
            {
                try
                {
                    Thread.sleep(5);
                }catch(Exception e)
                {

                }
                setCurrentFloor(i);
                showDisplay();
            }
        }
        door.openDoor(elevatorId);
    }

    public void setElevatorId(int elevatorId) {
        this.elevatorId = elevatorId;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public void setNextFloorStoppage(int nextFloorStoppage) {
        this.nextFloorStoppage = nextFloorStoppage;
    }

    public void setElevatorDirection(ElevatorDirection elevatorDirection) {
        this.elevatorDirection = elevatorDirection;
    }

    public void setDoor(Door door) {
        this.door = door;
    }

    public int getElevatorId() {
        return elevatorId;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getNextFloorStoppage() {
        return nextFloorStoppage;
    }

    public ElevatorDirection getElevatorDirection() {
        return elevatorDirection;
    }

    public Door getDoor() {
        return door;
    }
}