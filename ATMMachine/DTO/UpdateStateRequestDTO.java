package ATMMachine.DTO;

import ATMMachine.Enums.ATMState;

public class UpdateStateRequestDTO {
    private final String atmId;
    private final ATMState atmState;


    public UpdateStateRequestDTO(String atmId, ATMState atmState) {
        this.atmId = atmId;
        this.atmState = atmState;
    }

    public String getAtmId() {
        return atmId;
    }

    public ATMState getAtmState() {
        return atmState;
    }
}
