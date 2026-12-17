package ATMMachine.models;

import ATMMachine.Enums.CardType;

public class Card {
    private final long cardNumber;

    private final int pin ;

    private final String name;
    private final CardType cardType;
    private final String bankName;

    public Card(long cardNumber, int pin, String name, CardType cardType, String bankName){
        this.bankName=bankName;
        this.cardNumber=cardNumber;
        this.name=name;
        this.pin=pin;
        this.cardType=cardType;
    }

    public int getPin() {
        return pin;
    }

    public long getCardNumber() {
        return cardNumber;
    }

    public String getName() {
        return name;
    }

    public CardType getCardType() {
        return cardType;
    }

    public String getBankName() {
        return bankName;
    }

    // setters
    @Override
    public String toString(){
        return "Card{" +  "cardNumber=" + cardNumber+ ",pin="+ pin+ ", name="+ name+ ",cardType="+ cardType+ "bankName="+ bankName+"}";
    }
}
