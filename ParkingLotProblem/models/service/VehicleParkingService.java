package ParkingLotProblem.models.service;

import ParkingLotProblem.models.mobility.Vehicle;
import ParkingLotProblem.models.parking.ParkingSlot;

import java.util.Optional;

public class VehicleParkingService {
    private ParkingSlot parkingSlot;
    private Vehicle vehicle;

    public VehicleParkingService(ParkingSlot parkingSlot, Vehicle vehicle) {
        this.parkingSlot = parkingSlot;
        this.vehicle = vehicle;
    }


    public void ParkVehicle(){
        parkingSlot.setVehicle(Optional.of(vehicle));
    }
}
