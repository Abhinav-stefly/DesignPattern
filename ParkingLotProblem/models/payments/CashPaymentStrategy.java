package ParkingLotProblem.models.payments;

public class CashPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("pay using cash");
    }
}
