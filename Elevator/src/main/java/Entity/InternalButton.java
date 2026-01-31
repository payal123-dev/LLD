package Entity;

import Dispatcher.InternalDispatcher;
import ElevatorManager.ElevatorController;

public class InternalButton {

    private final ElevatorController controller;

    public InternalButton(ElevatorController controller) {
        this.controller = controller;
    }

    public void pressInternalButton(int floor)
    {
        InternalDispatcher internalDispatcher=InternalDispatcher.getInstance();
        internalDispatcher.submitInternalRequest(floor,controller);
    }
}
