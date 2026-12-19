package ATMMachine.api;

import ATMMachine.DTO.CreateTransactionRequestDTO;
import ATMMachine.DTO.GetAtmAmountRequestDTO;
import ATMMachine.DTO.UpdateStateRequestDTO;

public interface BackendAPI {

    int createTransaction(CreateTransactionRequestDTO createTransactionDTO);
    boolean updateState(UpdateStateRequestDTO updateStateDTO);
    int getAtmAmount(GetAtmAmountRequestDTO getAtmAmountRequestDTO);
}
