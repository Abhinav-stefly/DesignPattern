package ATMMachine.DTO;

import ATMMachine.models.ATM;

public class GetAtmAmountRequestDTO {
    private final String atmId;


    public GetAtmAmountRequestDTO(String atmId) {
        this.atmId = atmId;
    }

    public String getAtmId() {
        return atmId;
    }
}
