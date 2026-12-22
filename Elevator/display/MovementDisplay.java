package Elevator.display;

import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;
import Elevator.model.Elevator;

public interface MovementDisplay {
    void showLiftMoved(Elevator elevator);
    void doorOpened(Elevator elevator);
    void doorClosed(Elevator elevator);
}
