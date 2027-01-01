package ParkingLotProblem.models.parking;

import ParkingLotProblem.models.mobility.VehicleType;

import java.util.Arrays;

public class ElectricCarParkingSlot extends ParkingSlot implements ElectricSlot,CarSlot {

    public ElectricCarParkingSlot(int slotNo, ParkingFloor parkingFloor){
        super(slotNo,parkingFloor, Arrays.asList(VehicleType.ELECTRICBIKE,VehicleType.ELECTRICCAR));
    }

    @Override
    public void ChargeVehicle() {
        System.out.println("charging Vehicle");
    }
}
