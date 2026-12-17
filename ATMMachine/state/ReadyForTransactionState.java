package ATMMachine.state;

import ATMMachine.DTO.CreateTransactionRequestDTO;
import ATMMachine.Enums.ATMState;
import ATMMachine.api.BackendAPI;
import ATMMachine.models.ATM;

public class ReadyForTransactionState implements State{
 private final ATM atm;
 private final BackendAPI backendAPI;
    public ReadyForTransactionState(ATM atm, BackendAPI backendAPI) {
        this.atm = atm;
        this.backendAPI=backendAPI;
    }

    @Override
    public int initTransaction(){
        CreateTransactionRequestDTO createTransactionDTO = new CreateTransactionRequestDTO(this.atm.getAtmId());

        // global variable can be used in the function usign this
        int transactionId = this.backendAPI.createTransaction(createTransactionDTO);
        if(transactionId==0) throw new RuntimeException("transaction cannot be found");

        this.atm.ChangeState(new ReadCardDetailsAndPinState());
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
    return ATMState.READY_FOR_TRANSACTION;
};
}
