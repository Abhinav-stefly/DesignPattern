package Elevator.dto;

import Elevator.enums.Direction;

public class ExternalRequest {
    private final int floor;
    private final Direction direction;


    public ExternalRequest(int floor, Direction direction) {
        this.floor = floor;
        this.direction = direction;
    }

    public int getFloor() {
        return floor;
    }

    public Direction getDirection() {
        return direction;
    }
}
