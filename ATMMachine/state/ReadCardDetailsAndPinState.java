package ATMMachine.state;

import ATMMachine.Enums.ATMState;

public class ReadCardDetailsAndPinState implements State {

    @Override
    public int initTransaction(){
        return 0;
    }

    @Override
    public boolean readCardDetailandPin() {
        throw new IllegalStateException("cannot read card without detail and pin");
    }

    @Override
    public int dispenseCash(int transactionId){
        throw new IllegalStateException("cannot dispense cash without detail and pin");
    };
    @Override

    public  void ejectCard(){
        throw new IllegalStateException("cannot eject card without detail and pin");
    };

    @Override
    public boolean readCashWithdrawlDetails(int  transactionId, int amount){
        throw new IllegalStateException("cannot read cash withdrawnl details without detail and pin");
    };

    @Override

    public ATMState getState(){
        return ATMState.READ_CARD_DETAILS_AND_PIN;
    };
}
