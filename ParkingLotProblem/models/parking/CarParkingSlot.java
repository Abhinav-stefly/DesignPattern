package ParkingLotProblem.models.parking;

import ParkingLotProblem.models.mobility.VehicleType;

import java.util.Arrays;
import java.util.List;

public class CarParkingSlot extends ParkingSlot implements CarSlot{
    private String carNumber;


    public CarParkingSlot(int slotNo, ParkingFloor parkingFloor) {
        super(slotNo, parkingFloor, Arrays.asList(VehicleType.BIKE,VehicleType.CAR));
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }
}
