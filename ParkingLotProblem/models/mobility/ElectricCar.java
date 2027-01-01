package ParkingLotProblem.models.mobility;

public class ElectricCar extends Vehicle implements ElectricVehicle {

    public ElectricCar(String regNo, String color) {
        super(regNo, color, VehicleType.ELECTRICCAR);
    }

    @Override
    public int getBatteryLevel() {
        return 0;
    }

    @Override
    public void charge() {
        System.out.println("Electric charge");
    }

    public static class ElectricBike extends Vehicle implements ElectricVehicle{
        public ElectricBike(String regNo, String color) {
            super(regNo, color, VehicleType.ELECTRICBIKE);
        }

        @Override
        public void charge() {
            System.out.println("charging electric bike");
        }

        @Override
        public int getBatteryLevel() {
            return 0;
        }
    }
}
