package Elevator.model;

public class FloorStops {

    private final boolean[] stops;

    public FloorStops(int totalFloor) {
        this.stops = new boolean[totalFloor];
    }

    public void add(int floor){
        stops[floor]=true;
    }

    public void remove(int floor){
        stops[floor]=false;
    }

    public boolean contains(int floor){
return stops[floor];
    }

    public int count(){
        int sm=0;
        for(int i=0;i< stops.length; i++){
            if(stops[i]) sm++;
        }
        return sm;
    }

    public boolean isEmpty(){
        return count()==0;
    }

    public boolean hasAbove(int floor){
 for(int f=floor+1; f< stops.length; f++){
     if(stops[f]) return true;
 }
        return false;
    }

    public boolean hasBelow(int floor){
        for(int f=floor-1; f>=0; f--){
            if(stops[f]) return true;
        }
        return false;
    }


}
