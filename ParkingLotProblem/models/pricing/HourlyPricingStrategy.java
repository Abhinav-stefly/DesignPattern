package ParkingLotProblem.models.pricing;

public class HourlyPricingStrategy implements PricingStrategy{
    private final int PricePerHour;
    private int numberOfHours;

    public HourlyPricingStrategy(int pricePerHour) {
        PricePerHour = pricePerHour;
        this.numberOfHours=1;
    }

    public void setNumberOfHours(int numberOfHours) {
        this.numberOfHours = numberOfHours;
    }

    @Override
    public int calculatePrice() {
        return numberOfHours*PricePerHour;
    }
}
