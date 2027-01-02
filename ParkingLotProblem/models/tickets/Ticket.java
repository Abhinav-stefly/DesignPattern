package ParkingLotProblem.models.tickets;

import ParkingLotProblem.models.mobility.Vehicle;
import ParkingLotProblem.models.parking.ParkingSlot;
import ParkingLotProblem.models.payments.FastTagPaymentStrategy;
import ParkingLotProblem.models.payments.PaymentStrategy;
import ParkingLotProblem.models.pricing.ConstantlyPricingStrategy;
import ParkingLotProblem.models.pricing.HourlyPricingStrategy;
import ParkingLotProblem.models.pricing.PricingStrategy;

import java.util.List;
import java.util.Optional;

public class Ticket {
    private Integer entryTime;
    private Optional<Integer> exitTime;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;

    private Optional<PaymentStrategy> paymentStrategy;
    private PricingStrategyType pricingStrategyType;

    public Ticket(Integer entryTime, Vehicle vehicle, ParkingSlot parkingSlot) {
        this.entryTime = entryTime;

        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.paymentStrategy=Optional.of(new FastTagPaymentStrategy());

    }

    public void setExitTime(Integer exitTime) {
        this.exitTime = Optional.of(exitTime);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Optional.of(paymentStrategy);
    }

    public void setPricingStrategyType(PricingStrategyType pricingStrategyType) {
        this.pricingStrategyType = pricingStrategyType;
    }

    public void calculateAndPay(){
        int price=0;
    if(this.pricingStrategyType== PricingStrategyType.CONSTANTLY){
        PricingStrategy strategy = new ConstantlyPricingStrategy();
        price= strategy.calculatePrice();
    }
    else if(this.pricingStrategyType== PricingStrategyType.HOURLY){
        int numberofHours= exitTime.get()-entryTime;
        PricingStrategy strategy = new HourlyPricingStrategy(500, numberofHours);
        price= strategy.calculatePrice();
    }

 if(paymentStrategy.isPresent()){
     this.paymentStrategy.get().pay(price);
 }
 else{
     System.out.println("payment failed");
 }
        System.out.println("price"+price+" paid ");
     }

    public Integer getEntryTime() {
        return entryTime;
    }
}
