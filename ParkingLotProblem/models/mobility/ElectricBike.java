package ParkingLotProblem.models.mobility;

public class ElectricBike extends Vehicle implements ElectricVehicle{
    public ElectricBike(String regNo, String color) {
        super(regNo, color,VehicleType.ELECTRICBIKE);
    }

    @Override
    public void charge() {
        System.out.println("charging bike");
    }

    @Override
    public int getBatteryLevel() {
        return 0;
    }
}
