package Elevator;

import Elevator.display.ConsoleDisplay;
import Elevator.dto.ExternalRequest;
import Elevator.dto.InternalRequest;
import Elevator.enums.Direction;
import Elevator.enums.SelectionStrategyType;
import Elevator.factories.ElevatorFactory;
import Elevator.factories.SelectionStrategyTypeFactory;
import Elevator.model.Elevator;
import Elevator.service.*;
import Elevator.strategy.ElevatorSelectionStrategy;

import java.util.List;

public class Main {
    public static void main(String[] args) {
 int totalFloor =10;

        List<Elevator> elevators = ElevatorFactory.createElevators(totalFloor,new int[]{0,7});
        ConsoleDisplay display = new ConsoleDisplay();
        ElevatorSelectionStrategy selectionType = SelectionStrategyTypeFactory.createSelectionStrategyType(SelectionStrategyType.NEAREST);

        ElevatorDispatchService elevatorDispatchService=new ElevatorDispatchServiceImp(elevators,display,selectionType);
        ElevatorMovementService elevatorMovementService=new ElevatorMovementServiceImp(display);
        PendingRequestService pendingRequestService=new PendingRequestServiceImp(elevatorDispatchService,display);
        RequestValidator requestValidator= new RequestValidatorImp(totalFloor,elevators.size());

        ElevatorController controller = new ElevatorController(elevators,requestValidator,elevatorDispatchService,elevatorMovementService,pendingRequestService,display);
        ExternalRequest externalRequest=new ExternalRequest(5,Direction.UP);
        controller.requestElevator(externalRequest);
        controller.selectDestination(new InternalRequest(0,9));
        controller.step();
    }

}
