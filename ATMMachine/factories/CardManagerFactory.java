package ATMMachine.factories;

import ATMMachine.Enums.CardType;
import ATMMachine.services.CardManagerService;
import ATMMachine.services.CreditCardManagerService;
import ATMMachine.services.DebitCardManagerService;

public class CardManagerFactory {

    public static CardManagerService getCardManager(CardType cardType){
        CardManagerService cardManagerService = null;

        if(cardType.equals(CardType.DEBIT)) {
            cardManagerService = new DebitCardManagerService();
        }
            else if(cardType.equals(CardType.CREDIT)){
                cardManagerService = new CreditCardManagerService();
            }

            else {
                throw new IllegalArgumentException("Invalid card Type");
        }
     return cardManagerService;
    }
}
