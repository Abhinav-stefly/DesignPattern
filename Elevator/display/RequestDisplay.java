package Elevator.display;

import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;
import Elevator.model.Elevator;

public interface RequestDisplay {
    void showExternalRequest(Elevator elevator, ExternalRequest externalRequest);
    void showRequestQueued(ExternalRequest externalRequest);
    void showInternalRequest(InternalRequest internalRequest);
}
