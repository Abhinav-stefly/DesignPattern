package ParkingLotProblem.models.payments;

public class FastTagPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(float amount) {
        System.out.println("pay using fastTag");
    }
}
