package ATMMachine.api;

import ATMMachine.DTO.CreateTransactionRequestDTO;
import ATMMachine.DTO.GetAtmAmountRequestDTO;
import ATMMachine.DTO.UpdateStateRequestDTO;

public class NodeBackendAPI implements BackendAPI {
    // should be only rwsponsible for connecting to the backend and send response
    public int createTransaction(CreateTransactionRequestDTO createTransactionDTO){
        // validation

        return (int) Math.random()*1000;
    }

    @Override
    public boolean updateState(UpdateStateRequestDTO updateStateDTO) {
        // assume that there is the implementation that calls the backend to update the state of the ATM

        return true;
    }

    @Override
    public int getAtmAmount(GetAtmAmountRequestDTO getAtmAmountRequestDTO) {
        return 10000;
    }
}
