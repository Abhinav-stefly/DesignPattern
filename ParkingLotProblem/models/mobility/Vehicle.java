package ParkingLotProblem.models.mobility;

public abstract class Vehicle {
    private String RegNo;
    private String color;
    private VehicleType type;


    public Vehicle(String regNo, String color, VehicleType type) {
        this.RegNo = regNo;
        this.color = color;
        this.type = type;
    }

    public String getRegNo() {
        return RegNo;
    }

    public void setRegNo(String regNo) {
        this.RegNo = regNo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }
}
