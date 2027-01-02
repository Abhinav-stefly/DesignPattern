package ParkingLotProblem.models.pricing;

public class HourlyPricingStrategy implements PricingStrategy{
    private final int PricePerHour;
    private int numberOfHours;

    public HourlyPricingStrategy(int pricePerHour, int numberOfHours) {
        PricePerHour = pricePerHour;
        this.numberOfHours=numberOfHours;
    }



    @Override
    public int calculatePrice() {
        return numberOfHours*PricePerHour;
    }
}
