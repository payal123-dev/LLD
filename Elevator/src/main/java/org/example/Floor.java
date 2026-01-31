package org.example;

import Dispatcher.ExternalDispatcher;
import Entity.ExternalButton;
import enums.ElevatorDirection;

public class Floor {

    int floorNumber;
    ExternalButton upButton;
    ExternalButton downButton;

    public Floor(int floorNumber,ExternalDispatcher externalDispatcher) {
        this.floorNumber = floorNumber;
        this.upButton = new ExternalButton(externalDispatcher);
        this.downButton = new ExternalButton(externalDispatcher);
    }

    public void pressUpButton()
    {
        upButton.pressButton(floorNumber, ElevatorDirection.UP);
    }

    public void pressDownButton()
    {
        upButton.pressButton(floorNumber, ElevatorDirection.DOWN);
    }
}
