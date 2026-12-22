package Elevator.display;

import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;
import Elevator.model.Elevator;

public class ConsoleDisplay implements MovementDisplay, RequestDisplay {

    @Override
    public void showLiftMoved(Elevator elevator) {
        System.out.println("Elevator "+ elevator.getId()+ " moved from floor :"+elevator.getCurrentFloor()+ " in direction "+elevator.getDirection());
    }

    @Override
    public void doorOpened(Elevator elevator) {
        System.out.println("Elevator "+ elevator.getId()+"door opened at floor "+elevator.getCurrentFloor());
    }

    @Override
    public void doorClosed(Elevator elevator) {
        System.out.println("Elevator "+ elevator.getId()+"door closed at floor "+elevator.getCurrentFloor());
    }

    @Override
    public void showExternalRequest(Elevator elevator, ExternalRequest externalRequest) {
        System.out.println(" External request :"+elevator.getId()+ " at floor :"+externalRequest.getFloor()+" "+externalRequest.getDirection());
    }

    @Override
    public void showRequestQueued(ExternalRequest externalRequest) {
        System.out.println(" External request :"+externalRequest.getFloor()+" "+externalRequest.getDirection()+ " none available, queued");
    }

    @Override
    public void showInternalRequest(InternalRequest internalRequest) {
        System.out.println(" Internal request "+internalRequest.getElevatorId()+" floor :"+internalRequest.getFloor());
    }
}
