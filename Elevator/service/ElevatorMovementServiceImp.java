package Elevator.service;

import Elevator.display.MovementDisplay;
import Elevator.enums.Direction;
import Elevator.model.Elevator;

public class ElevatorMovementServiceImp implements ElevatorMovementService {
    private MovementDisplay movementDisplay;


    public ElevatorMovementServiceImp(MovementDisplay movementDisplay) {
        this.movementDisplay = movementDisplay;
    }

    @Override
    public void step(Elevator elevator) {
        if(elevator.shouldStopHere()){
            serveCurrentFloor(elevator);
        }
        else if(elevator.hasStops()){
            updateDirection(elevator);
            elevator.moveOneFloor();
            movementDisplay.showLiftMoved(elevator);
        }
        if(!elevator.hasStops()){
            elevator.setDirection(Direction.IDLE);
        }
    }

    private void serveCurrentFloor(Elevator elevator){
        elevator.clearCurrentStops();
        elevator.getDoor().open();
        movementDisplay.doorOpened(elevator);
        elevator.getDoor().close();
        movementDisplay.doorClosed(elevator);
    }

    private void updateDirection(Elevator elevator){
        Direction current = elevator.getDirection();

        if(current==Direction.UP && !elevator.hasFloorAbove()){
            elevator.setDirection(Direction.DOWN);
        }
        else if(current== Direction.DOWN && !elevator.hasFloorBelow()){
            elevator.setDirection(Direction.UP);
        }
        else if(current==Direction.IDLE){
            elevator.setDirection(elevator.hasFloorAbove() ? Direction.UP : Direction.DOWN);
        }
    }
}
