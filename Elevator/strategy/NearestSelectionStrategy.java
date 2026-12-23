package Elevator.strategy;

import Elevator.enums.Direction;
import Elevator.model.Elevator;

import java.util.List;

public class NearestSelectionStrategy implements ElevatorSelectionStrategy {
    @Override
    public Elevator select(List<Elevator> elevators, int floor, Direction direction) {
        Elevator bestElevator = null;
        int minDistance=Integer.MAX_VALUE;

        for(Elevator e : elevators){
            int currentFloor = e.getCurrentFloor();
            Direction currentDirection = e.getDirection();
            if(Math.abs(currentFloor-floor)<minDistance && currentDirection==direction){
                minDistance=Math.abs(currentFloor-floor);
                bestElevator=e;
            }
        }
        return bestElevator;
    }
}
