package ATMMachine.models;

import ATMMachine.DTO.UpdateStateRequestDTO;
import ATMMachine.api.BackendAPI;
import ATMMachine.api.NodeBackendAPI;
import ATMMachine.state.ReadyForTransactionState;
import ATMMachine.state.State;

public class ATM {
    private final String atmId;
    private  State state;
    private final BackendAPI backendAPI;
    public ATM (String atmId){
        this.atmId=atmId;
        this.backendAPI = new NodeBackendAPI();
        this.state= new ReadyForTransactionState(this);
    }

    public String getAtmId() {
        return atmId;
    }
    public void ChangeState(State newState){
this.state= newState;
// now call the server state persist the change
        this.backendAPI.updateState(new UpdateStateRequestDTO(this.atmId,newState.getState()));
    }

    public void changeS() {

    }
}
