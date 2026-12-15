package ATMMachine.state;

import ATMMachine.Enums.ATMState;

public class ReadyForTransaction implements State{

    @Override
    public int initTransaction(){
        return 0;
    }

    @Override
    public boolean readCardDetailandPin() {
        return false;
    }

    @Override
  public int dispenseCash(int transactionId){
        return 0;
    };
@Override

 public  void ejectCard(){

};

@Override
  public boolean readCashWithdrawlDetails(int  transactionId, int amount){
    return false;
};

@Override

  public ATMState getState(){
    return null;
};
}
