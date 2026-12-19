package ATMMachine.services;

import ATMMachine.DTO.GetAtmAmountRequestDTO;
import ATMMachine.api.BackendAPI;
import ATMMachine.api.NodeBackendAPI;
import ATMMachine.models.ATM;

public class CashDispenseServiceImp implements CashDispenseService {
    private final BackendAPI backendAPI;


    public CashDispenseServiceImp() {
        this.backendAPI = new NodeBackendAPI();
    }

    @Override
    public void dispenseCash(ATM atm, int amount) {

        int atmAmount = this.backendAPI.getAtmAmount(new GetAtmAmountRequestDTO(atm.getAtmId()));
        if(atmAmount<amount){
            throw new RuntimeException("Atm doesnot have cash to dispense");
        }
        else{
            System.out.println("Dispensing cash "+ amount);
        }
    }
}
