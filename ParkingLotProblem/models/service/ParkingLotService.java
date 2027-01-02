package ParkingLotProblem.models.service;

import ParkingLotProblem.models.parking.FindSlotParking;
import ParkingLotProblem.models.parking.ParkingLot;
import ParkingLotProblem.models.tickets.Ticket;

public class ParkingLotService {
    private ParkingLot parkingLot;
    private FindSlotParking findSlotParking;
    private VehicleParkingService vehicleParkingService;

    private Ticket ticket;

    public ParkingLotService(ParkingLot parkingLot, FindSlotParking findSlotParking, VehicleParkingService vehicleParkingService, Ticket ticket) {
        this.parkingLot = parkingLot;
        this.findSlotParking = findSlotParking;
        this.vehicleParkingService = vehicleParkingService;
        this.ticket = ticket;
    }

    public void ParkVehicle(){
        this.vehicleParkingService.ParkVehicle();
    }

    public void issueTicketandPay(){
        this.ticket.calculateAndPay();
    }
}
