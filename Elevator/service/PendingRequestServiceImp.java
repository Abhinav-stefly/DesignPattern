package Elevator.service;

import Elevator.display.RequestDisplay;
import Elevator.dto.ExternalRequest;
import Elevator.model.Elevator;

import java.util.Queue;

public class PendingRequestServiceImp implements PendingRequestService{
    private final Queue<ExternalRequest> externalRequests;
    private final ElevatorDispatchService elevatorDispatchService;
    private final RequestDisplay requestDisplay;


    public PendingRequestServiceImp(Queue<ExternalRequest> externalRequests, ElevatorDispatchService elevatorDispatchService, RequestDisplay requestDisplay) {
        this.externalRequests = externalRequests;
        this.elevatorDispatchService = elevatorDispatchService;
        this.requestDisplay = requestDisplay;
    }

    @Override
    public void add(ExternalRequest externalRequest) {
        externalRequests.add(externalRequest);
        requestDisplay.showRequestQueued(externalRequest);
    }

    @Override
    public void retryAll() {
        int totalPendingRequest = externalRequests.size();

        for (int i = 0; i < totalPendingRequest; i++) {
            ExternalRequest externalRequest = externalRequests.poll();
            if(!elevatorDispatchService.dispatch(externalRequest)){
                externalRequests.add(externalRequest);
            }
        }
    }

    @Override
    public boolean hasPending() {

        return !externalRequests.isEmpty();
    }
}
