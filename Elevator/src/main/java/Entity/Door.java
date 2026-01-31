package Entity;

import enums.DoorState;

public class Door {
    private DoorState doorState;
    public Door() {
        this.doorState = DoorState.CLOSED;
    }

    public void openDoor(int id)
    {
        doorState=DoorState.OPEN;
        System.out.println("Opening the elevator door of elevator"+id);
    }
    public void closeDoor(int id)
    {
        doorState=DoorState.CLOSED;
        System.out.println("Closing the elevator door of elevator"+id);
    }

}
