package Elevator.factories;

import Elevator.model.Elevator;

import java.util.ArrayList;
import java.util.List;

public class ElevatorFactory {


    public static List<Elevator> createElevators(int totalFloor, int[] startFloor){
        List<Elevator> elevators = new ArrayList<>();
        for(int i=0; i<startFloor.length; i++){
            elevators.add(new Elevator(i,totalFloor,startFloor[i]));
        }
   return elevators; }
}
