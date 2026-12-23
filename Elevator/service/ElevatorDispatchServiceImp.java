package Elevator.service;

import Elevator.display.RequestDisplay;
import Elevator.dto.ExternalRequest;
import Elevator.enums.Direction;
import Elevator.model.Elevator;
import Elevator.strategy.ElevatorSelectionStrategy;

import java.util.List;

public class ElevatorDispatchServiceImp implements ElevatorDispatchService{
private final List<Elevator> elevators;
private final RequestDisplay requestDisplay;
private final ElevatorSelectionStrategy elevatorSelectionStrategy;


    public ElevatorDispatchServiceImp(List<Elevator> elevators, RequestDisplay requestDisplay, ElevatorSelectionStrategy elevatorSelectionStrategy) {
        this.elevators = elevators;
        this.requestDisplay = requestDisplay;
        this.elevatorSelectionStrategy = elevatorSelectionStrategy;
    }

    @Override
    public boolean dispatch(ExternalRequest externalRequest) {
        Elevator bestElevator = elevatorSelectionStrategy.select(elevators,externalRequest.getFloor(),externalRequest.getDirection());
        if(bestElevator==null) return false;
        bestElevator.addStop(externalRequest.getFloor());
        requestDisplay.showRequestQueued(externalRequest);
        return true;
    }
}
