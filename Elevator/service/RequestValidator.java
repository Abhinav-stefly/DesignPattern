package Elevator.service;

import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;

public interface RequestValidator {
    void validateExternalRequest(ExternalRequest externalRequest);
    void validateInternalRequest(InternalRequest internalRequest);
}
