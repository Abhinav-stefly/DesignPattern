package ParkingLotProblem.models.parking;

import ParkingLotProblem.models.mobility.VehicleType;

import java.util.Arrays;
import java.util.List;

public class ElectricBikeParkingSlot extends ParkingSlot implements BikeSlot, ElectricSlot {
    public ElectricBikeParkingSlot(int slotNo, ParkingFloor parkingFloor) {
        super(slotNo, parkingFloor, Arrays.asList(VehicleType.ELECTRICBIKE));
    }

    @Override
    public void ChargeVehicle() {

    }
}
