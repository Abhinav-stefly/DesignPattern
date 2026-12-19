package ATMMachine.state;

import ATMMachine.Enums.ATMState;
import ATMMachine.factories.CardManagerFactory;
import ATMMachine.models.ATM;
import ATMMachine.models.Card;
import ATMMachine.services.CardManagerService;
import ATMMachine.services.CashDispenseService;
import ATMMachine.services.CashDispenseServiceImp;

public class DispensingCashState implements State{
    public final ATM atm;
 public final CashDispenseService cashDispenseService;

    public DispensingCashState(ATM atm) {
        this.atm = atm;
        this.cashDispenseService = new CashDispenseServiceImp();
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
       CardManagerService managerCard = CardManagerFactory.getCardManager(card.getCardType());
       boolean isTxnSuccessful = managerCard.doTransaaction(card,amount,transactionId);

       if(isTxnSuccessful){
           this.cashDispenseService.dispenseCash(this.atm,amount);
           this.atm.ChangeState(new EjectingCardState(this.atm));
       }
       else{
           System.out.println("something went wrong");
           this.atm.ChangeState(new ReadyForTransactionState(this.atm));
       }
        return 0;
    };
    @Override

    public  void ejectCard(){
        throw new IllegalStateException("cannot eject card");
    };

    @Override
    public boolean readCashWithdrawlDetails(Card card,int  transactionId, int amount){
        throw new IllegalStateException("cannot read card details now");
    };

    @Override

    public ATMState getState(){
        return ATMState.DISPENSING_CASH;
    };

    @Override
    public boolean cancelTransaction(int transactionId){

      throw new IllegalStateException("cannot cancel the transaction now");

    }
}
