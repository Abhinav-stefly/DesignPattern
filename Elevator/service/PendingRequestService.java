package Elevator.service;

import Elevator.dto.ExternalRequest;

public interface PendingRequestService {
    void add(ExternalRequest externalRequest);
    void retryAll();
    boolean hasPending();
}
