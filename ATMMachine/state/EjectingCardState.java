package ATMMachine.state;

import ATMMachine.Enums.ATMState;
import ATMMachine.factories.CardManagerFactory;
import ATMMachine.models.ATM;
import ATMMachine.models.Card;
import ATMMachine.services.CardManagerService;

import java.sql.SQLOutput;

public class EjectingCardState implements State {
    private final ATM atm;

    public EjectingCardState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction(){
        throw new IllegalStateException("cannot init transaction again");
    }

    @Override
    public boolean readCardDetailandPin(Card card, String pin) {
        throw new IllegalStateException("cannot read card detail again");
    }
    @Override
    public int dispenseCash(Card card,int amount,int transactionId){
      throw new IllegalStateException("cash already dispensed");
    };
    @Override

    public  void ejectCard(){
        System.out.println("Card ejected, please take it");
        this.atm.ChangeState(new ReadyForTransactionState(this.atm));
    };

    @Override
    public boolean readCashWithdrawlDetails(Card card,int  transactionId, int amount){
        throw new IllegalStateException("cannot read card details now");
    };

    @Override

    public ATMState getState(){
        return ATMState.EJECTING_CASH;
    };

    @Override
    public boolean cancelTransaction(int transactionId){

        throw new IllegalStateException("cannot cancel the transaction now");

    }
}
