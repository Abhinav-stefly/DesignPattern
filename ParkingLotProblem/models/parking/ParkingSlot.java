package ParkingLotProblem.models.parking;

import ParkingLotProblem.models.mobility.Vehicle;
import ParkingLotProblem.models.mobility.VehicleType;

import java.util.List;
import java.util.Optional;

public abstract class ParkingSlot {
  private final List<VehicleType> supportedVehicleType;
   private ParkingSlotStatus status;
   private final int slotNo;
   private ParkingFloor parkingFloor;
   private Optional<Vehicle> vehicle;


    public ParkingSlot( int slotNo, ParkingFloor parkingFloor, List<VehicleType> supportedVehicleType) {

        this.status = ParkingSlotStatus.EMPTY;
        this.slotNo = slotNo;
        this.parkingFloor = parkingFloor;
        this.parkingFloor.addParkingSlot(this);
        this.supportedVehicleType=supportedVehicleType;
    }

    public int getSlotNo() {
        return slotNo;
    }

    public ParkingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ParkingSlotStatus status) {
        this.status = status;
    }

    public ParkingFloor getParkingFloor() {
        return parkingFloor;
    }

    public Optional<Vehicle> getVehicle() {
        return vehicle;
    }

    public void setVehicle(Optional<Vehicle> vehicle) {
        boolean isVehicleSupported = supportedVehicleType.contains(vehicle.get().getType());

        if(isVehicleSupported){
            this.vehicle = vehicle;
            this.status= ParkingSlotStatus.OCCUPIED;
            System.out.println(" vehicle parked");
            return;
        }
        System.out.println("vehicle type not supported");
    }

    public void removeVehicle(){
        this.status=ParkingSlotStatus.EMPTY;
        this.vehicle=Optional.empty();
    }

    public List<VehicleType> getSupportedVehicleType() {
        return supportedVehicleType;
    }
    public boolean isSlotAvailable(){
        return this.status==ParkingSlotStatus.EMPTY;
    }
}
