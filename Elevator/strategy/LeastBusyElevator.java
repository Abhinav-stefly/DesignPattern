package Elevator.strategy;

import Elevator.enums.Direction;
import Elevator.model.Elevator;

import java.util.List;

public class LeastBusyElevator implements ElevatorSelectionStrategy{

    @Override
    public Elevator select(List<Elevator> elevators, int floor, Direction direction) {
        int lessLoad=Integer.MAX_VALUE;
        Elevator bestElevator=null;
        for(Elevator e: elevators){
          int load= e.getPendingCount();

          if(load<lessLoad){
              lessLoad=load;
              bestElevator=e;
          }
        }
        return bestElevator;
    }
}
