package ATMMachine.state;

import ATMMachine.Enums.ATMState;
import ATMMachine.factories.CardManagerFactory;
import ATMMachine.models.ATM;
import ATMMachine.models.Card;
import ATMMachine.services.CardManagerService;

public class ReadCardDetailsAndPinState implements State {
 private final ATM atm;

    public ReadCardDetailsAndPinState(ATM atm) {
        this.atm = atm;
    }


    @Override
    public int initTransaction(){
       throw new IllegalStateException("cannot init transaction without detail and pin");
    }

    @Override
    public boolean readCardDetailandPin(Card card, String pin) {
        CardManagerService cardManagerService = CardManagerFactory.getCardManager(card.getCardType());
        boolean isCardValid = cardManagerService.validateCard(card,pin);
        if(isCardValid){
            this.atm.ChangeState(new ReadingCashWithdrawlDetailsState(this.atm));
        }
        else{
            this.atm.ChangeState(new ReadyForTransactionState(this.atm));
        }

        return isCardValid;
    }
    @Override
    public int dispenseCash(Card card, int amount,int transactionId){
        throw new IllegalStateException("cannot dispense cash without detail and pin");
    };
    @Override

    public  void ejectCard(){
        throw new IllegalStateException("cannot eject card without detail and pin");
    };

    @Override
    public boolean readCashWithdrawlDetails(Card card,int  transactionId, int amount){
        throw new IllegalStateException("cannot read cash withdrawnl details without detail and pin");
    };

    @Override

    public ATMState getState(){
        return ATMState.READ_CARD_DETAILS_AND_PIN;
    };

    @Override
    public boolean cancelTransaction(int transactionId){

        this.atm.ChangeState(new ReadyForTransactionState(this.atm));
        return true;

    }

}
