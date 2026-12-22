package Elevator.dto;

public class InternalRequest {
    private final int ElevatorId;
    private final int floor;


    public InternalRequest(int elevatorId, int floor) {
        ElevatorId = elevatorId;
        this.floor = floor;
    }

    public int getElevatorId() {
        return ElevatorId;
    }

    public int getFloor() {
        return floor;
    }
}
