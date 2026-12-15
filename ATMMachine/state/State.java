package ATMMachine.state;

import ATMMachine.Enums.ATMState;

public interface State {
    int initTransaction();

    boolean readCardDetailandPin();

    int dispenseCash(int transactionId);

    void ejectCard();
    boolean readCashWithdrawlDetails(int  transactionId, int amount);
    ATMState getState();
}
