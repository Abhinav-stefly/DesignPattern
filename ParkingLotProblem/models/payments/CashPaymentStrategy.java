package ParkingLotProblem.models.payments;

public class CashPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(float amount) {
        System.out.println("pay using cash");
    }
}
