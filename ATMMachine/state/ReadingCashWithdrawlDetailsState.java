package ATMMachine.state;

import ATMMachine.Enums.ATMState;
import ATMMachine.factories.CardManagerFactory;
import ATMMachine.models.ATM;
import ATMMachine.models.Card;
import ATMMachine.services.CardManagerService;

public class ReadingCashWithdrawlDetailsState implements State{

    private final ATM atm;

    public ReadingCashWithdrawlDetailsState(ATM atm) {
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
        throw new IllegalStateException("cannot dispense cash without detail and pin");
    };
    @Override

    public  void ejectCard(){
        throw new IllegalStateException("cannot eject card without detail and pin");
    };

    @Override
    public boolean readCashWithdrawlDetails(Card card,int  transactionId, int amount){
       CardManagerService managerCard = CardManagerFactory.getCardManager(card.getCardType());
       boolean isWithdrawlValid = managerCard.validateWithdrawl(transactionId,amount);
       if(isWithdrawlValid){
           this.atm.ChangeState(new ReadyForTransactionState(this.atm));
       }
       else{
           this.atm.ChangeState(new ReadyForTransactionState(this.atm));
       }
        return false;
    };

    @Override

    public ATMState getState(){
        return ATMState.READING_CASH_WITHDRAWL_DETAILS;
    };

    @Override
    public boolean cancelTransaction(int transactionId){

        this.atm.ChangeState(new ReadyForTransactionState(this.atm));
        return true;

    }

}
