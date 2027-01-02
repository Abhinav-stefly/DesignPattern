package ParkingLotProblem.models.parking;

import java.util.List;

public class LinearSearchFinding implements FindSlotParking{
    private int minFLoor =Integer.MAX_VALUE;
    private int minSLot =Integer.MIN_VALUE;
    @Override


    public ParkingSlot findSlot(ParkingLot parkingLot) {
        List<ParkingFloor> parkingFloorList = parkingLot.getParkingFloors();
        ParkingSlot bestParkingSlot = null;

        for(int i=0; i< parkingFloorList.size(); i++){
            int floorNo = parkingFloorList.get(i).getFloorNo();
            if(floorNo<minFLoor){
                minFLoor=floorNo;
                List<ParkingSlot> parkingSlots = parkingFloorList.get(i).getParkingSlots();

                for(int j=0; j<parkingSlots.size(); j++){
                    if(minSLot<parkingSlots.get(i).getSlotNo() && parkingSlots.get(i).isSlotAvailable()){
                        minSLot=parkingSlots.get(i).getSlotNo();
                        bestParkingSlot=parkingSlots.get(i);
                    }
                }
            }

        }
        return bestParkingSlot;
    }
}
