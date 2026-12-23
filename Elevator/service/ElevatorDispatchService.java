package Elevator.service;

import Elevator.dto.ExternalRequest;

public interface ElevatorDispatchService {
    boolean dispatch(ExternalRequest externalRequest);
}
