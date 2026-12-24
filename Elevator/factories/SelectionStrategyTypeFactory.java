package Elevator.factories;

import Elevator.enums.SelectionStrategyType;
import Elevator.strategy.ElevatorSelectionStrategy;
import Elevator.strategy.LeastBusyElevator;
import Elevator.strategy.NearestSelectionStrategy;

public class SelectionStrategyTypeFactory {

    public static ElevatorSelectionStrategy createSelectionStrategyType(SelectionStrategyType type){
        switch (type){
            case NEAREST:
                return new NearestSelectionStrategy();
            case LEAST_BUSY:
                return new LeastBusyElevator();
            default:
                throw new RuntimeException("invalid strategy type");
        }
    }
}
