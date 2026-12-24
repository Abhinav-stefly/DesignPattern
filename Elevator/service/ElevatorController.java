package Elevator.service;

import Elevator.display.RequestDisplay;
import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;
import Elevator.enums.Direction;
import Elevator.model.Elevator;

import java.util.List;

public class ElevatorController {
    private final List<Elevator> eLevatorList;
    private final RequestValidator requestValidator;
    private final ElevatorDispatchService elevatorDispatchService;
    private final ElevatorMovementService elevatorMovementService;
    private final PendingRequestService pendingRequestService;
    private final RequestDisplay display;


    public ElevatorController(List<Elevator> eLevatorList, RequestValidator requestValidator, ElevatorDispatchService elevatorDispatchService, ElevatorMovementService elevatorMovementService, PendingRequestService pendingRequestService, RequestDisplay display) {
        this.eLevatorList = eLevatorList;
        this.requestValidator = requestValidator;
        this.elevatorDispatchService = elevatorDispatchService;
        this.elevatorMovementService = elevatorMovementService;
        this.pendingRequestService = pendingRequestService;
        this.display = display;
    }
// passenger outside press floor up or down
    public void requestElevator(ExternalRequest externalRequest){
        int floorReq = externalRequest.getFloor();
        Direction dirReq = externalRequest.getDirection();
        requestValidator.validateExternalRequest(externalRequest);
      boolean reqMoved =  elevatorDispatchService.dispatch(externalRequest);
      if(!reqMoved)pendingRequestService.add(externalRequest);


    }// passenger inside press floor x to stop

    public void selectDestination(InternalRequest internalRequest){
        int elevatorId = internalRequest.getElevatorId();
        int floor = internalRequest.getFloor();

        requestValidator.validateInternalRequest(internalRequest);
        eLevatorList.get(elevatorId).addStop(floor);
        display.showInternalRequest(internalRequest);
    }
    // lift chalao ek floor
    public void step(){
        pendingRequestService.retryAll();
        for(Elevator e : eLevatorList){
            elevatorMovementService.step(e);
        }
    }
    public boolean hasWork(){
        if(pendingRequestService.hasPending()) return true;

        for(Elevator e : eLevatorList){
            if(e.hasStops()) return true;
        }
    return false;}
}
