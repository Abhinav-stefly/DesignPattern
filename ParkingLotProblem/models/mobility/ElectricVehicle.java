package ParkingLotProblem.models.mobility;

public interface ElectricVehicle {
    void charge();
    int getBatteryLevel();

    class Bike extends Vehicle {
        public Bike(String regNo, String color) {
            super(regNo, color, VehicleType.BIKE);
        }
    }
}
