package Elevator.model;

import Elevator.enums.DoorStatus;

public class Door {
    private DoorStatus status = DoorStatus.CLOSED;

    public void open(){
        this.status=DoorStatus.OPEN;
    }

    public void close(){
        this.status=DoorStatus.CLOSED;
    }

    public DoorStatus getStatus() {
        return status;
    }
}
