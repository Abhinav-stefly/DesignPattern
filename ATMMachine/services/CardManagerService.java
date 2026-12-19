package ATMMachine.services;

import ATMMachine.models.Card;

public interface CardManagerService {
    boolean validateCard(Card card, String pin);
    boolean validateWithdrawl(int transactionId, double amount);
    boolean doTransaaction(Card card, double amount, int transactionId);

}
