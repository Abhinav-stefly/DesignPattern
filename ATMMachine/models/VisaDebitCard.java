package ATMMachine.models;

import ATMMachine.Enums.CardType;

public class VisaDebitCard extends Card implements Debit,Visa {

    public VisaDebitCard(long cardNumber, int pin, String name, CardType cardType, String bankName) {
        super(cardNumber, pin, name, cardType, bankName);
    }
    @Override
    public void ConnectToVisa(){

        System.out.println("connecting to visa");
    }

    @Override
    public void MakePayments() {
        this.ConnectToVisa();
        this.ConnectToVisa();
    }
}
