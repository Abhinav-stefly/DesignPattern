package Elevator.model;

import Elevator.enums.Direction;

public class Elevator {
    private final int id;
    private Direction direction;
    private final FloorStops floorStops;
    private final Door door;
    private int currentFloor;


    public Elevator(int id, Direction direction, FloorStops floorStops, Door door, int currentFloor) {
        this.id = id;
        this.direction = direction;
        this.floorStops = floorStops;
        this.door = door;
        this.currentFloor = currentFloor;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getId() {
        return id;
    }

    public Direction getDirection() {
        return direction;
    }

    public Door getDoor() {
        return door;
    }

    public FloorStops getFloorStops() {
        return floorStops;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getPendingCount(){
        return floorStops.count();
    }

    public boolean isIdle(){
        return direction== Direction.IDLE;
    }

    public boolean hasStops(){
        return !floorStops.isEmpty();
    }

    public boolean hasPendingFloor(){
        return floorStops.count()!=0;
    }

    public boolean hasFloorAbove(){
        return floorStops.hasAbove(currentFloor);
    }

    public boolean hasFloorBelow(){
        return  floorStops.hasBelow(currentFloor);
    }
  public void clearCurrentStops(){
        floorStops.remove(currentFloor);
  }

  public boolean shouldStopHere() {
        return floorStops.contains(currentFloor);
  }
    public void addStop(int floor){
        floorStops.add(floor);
        if(isIdle() && floor !=currentFloor){
            direction = floor > currentFloor ? Direction.UP : Direction.DOWN;
        }
    }

    public void moveOneFloor(){
        if(direction == Direction.DOWN) currentFloor--;
        else if(direction== Direction.UP) currentFloor++;
    }

    public boolean canTake(int floor){
        if(isIdle()) return true;
        if(direction==Direction.DOWN && floor<currentFloor) return true;
        else if(direction==Direction.UP && floor>currentFloor) return true;

        return false;
    }

}
