package Elevator.strategy;

import Elevator.enums.Direction;
import Elevator.model.Elevator;

import java.util.List;

public interface ElevatorSelectionStrategy {
    Elevator select(List<Elevator> elevators, int floor, Direction direction);

}
