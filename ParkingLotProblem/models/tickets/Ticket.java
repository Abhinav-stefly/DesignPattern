package ParkingLotProblem.models.tickets;

import ParkingLotProblem.models.mobility.Vehicle;
import ParkingLotProblem.models.parking.ParkingSlot;
import ParkingLotProblem.models.payments.PaymentStrategy;
import ParkingLotProblem.models.pricing.PricingStrategy;

import java.util.List;
import java.util.Optional;

public class Ticket {
    private Integer entryTime;
    private Optional<Integer> exitTime;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private List<PricingStrategy> pricingStrategies;
    private Optional<PaymentStrategy> paymentStrategy;

    public Ticket(Integer entryTime, Vehicle vehicle, ParkingSlot parkingSlot, List<PricingStrategy> pricingStrategies) {
        this.entryTime = entryTime;

        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.pricingStrategies=pricingStrategies;
    }

    public void setExitTime(Integer exitTime) {
        this.exitTime = Optional.of(exitTime);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Optional.of(paymentStrategy);
    }
    public void calculateAndPay(){

    }
}
