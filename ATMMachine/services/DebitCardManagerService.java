package ATMMachine.services;

import ATMMachine.models.Card;

public class DebitCardManagerService implements CardManagerService {

    @Override
    public boolean validateCard(Card card, String pin){
        return false;
    }

    @Override
   public boolean validateWithdrawl(int transactionId, double amount){

        return false;
    };

    @Override
    public boolean doTransaaction(Card card, double amount, int transactionId){
        return false;
    };
}
