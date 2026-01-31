package Entity;

import Dispatcher.ExternalDispatcher;
import enums.ElevatorDirection;

public class ExternalButton {
    ExternalDispatcher externalDispatcher;

    public ExternalButton(ExternalDispatcher externalDispatcher) {
        this.externalDispatcher=externalDispatcher;
    }

    public ExternalDispatcher getExternalDispatcher() {
        return externalDispatcher;
    }


    public void pressButton(int floorRequest, ElevatorDirection elevatorDirection)
    {
        externalDispatcher.submitExternalRequest(floorRequest,elevatorDirection);
    }
}
