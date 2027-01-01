package ParkingLotProblem.models.pricing;

public class ConstantlyPricingStrategy implements PricingStrategy {


    @Override
    public int calculatePrice() {
        return 500;
    }
}
