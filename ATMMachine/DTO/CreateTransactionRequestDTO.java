package ATMMachine.DTO;

public class CreateTransactionRequestDTO {
    public final String atmId;


    public CreateTransactionRequestDTO(String atmId) {
        this.atmId = atmId;
    }

    public String getAtmId() {
        return atmId;
    }
}
