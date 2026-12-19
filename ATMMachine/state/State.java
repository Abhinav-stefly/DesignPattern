package ATMMachine.state;

import ATMMachine.Enums.ATMState;
import ATMMachine.models.Card;

public interface State {
    int initTransaction();

    boolean readCardDetailandPin(Card card, String pin);

    int dispenseCash(Card card, int amount,int transactionId);
 boolean cancelTransaction(int transactionId);
    void ejectCard();
    boolean readCashWithdrawlDetails(Card card, int  transactionId, int amount);
    ATMState getState();
}
