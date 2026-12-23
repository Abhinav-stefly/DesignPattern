package Elevator.service;

import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;
import Elevator.enums.Direction;

public class RequestValidatorImp implements RequestValidator {
    private final int totalFloor;
    private final int totalElevators;


    public RequestValidatorImp(int totalFloor, int totalElevators) {
        this.totalFloor = totalFloor;
        this.totalElevators = totalElevators;
    }

    @Override
    public void validateExternalRequest(ExternalRequest externalRequest) {
        int floor = externalRequest.getFloor();
        Direction dir = externalRequest.getDirection();

        if(floor==totalFloor && dir==Direction.UP){
            throw new IllegalArgumentException(" Invalid direction ");
        }
        else if(floor ==0 && dir==Direction.DOWN){
            throw new IllegalArgumentException(" Invalid direction ");
        }
    }
    @Override
    public void validateInternalRequest(InternalRequest request) {
        if (request.getElevatorId() < 0 || request.getElevatorId() >= totalElevators) {
            throw new IllegalArgumentException("Invalid elevator: " + request.getElevatorId());
        }
        validateFloor(request.getFloor());
    }

    private void validateFloor(int floor){
        if(floor>totalFloor || floor<0) throw new IllegalArgumentException("Invalid floor "+floor);
    }
}
