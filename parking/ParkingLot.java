package parking;

import java.util.ArrayList;

import entrypanel.EntryPanel;
import exitpanel.ExitPanel;
import parkingticket.ParkingTicket;

public class ParkingLot {
    
    private long parkingLotId;
    private String parkingLotName;
    private String location;
    private EntryPanel entryPanel;
    private ExitPanel exitPanel;
    private ArrayList<ParkingFloor> parkingFloors;

    
    public ParkingLot() {
    }


    public ParkingLot(long parkingLotId, String parkingLotName, String location, EntryPanel entryPanel,
            ExitPanel exitPanel, ArrayList<ParkingFloor> parkingFloors) {
        this.parkingLotId = parkingLotId;
        this.parkingLotName = parkingLotName;
        this.location = location;
        this.entryPanel = entryPanel;
        this.exitPanel = exitPanel;
        this.parkingFloors = parkingFloors;
    }

    public void issueTicket(ParkingTicket ticket){
        System.out.print(ticket.getVehicle().getVehicleRegistrationNumber()+" has been issued a parking ticket for spot: "+ ticket.getParkingSpot().getParkingSpotId());
    }


    public long getParkingLotId() {
        return parkingLotId;
    }


    public void setParkingLotId(long parkingLotId) {
        this.parkingLotId = parkingLotId;
    }


    public String getParkingLotName() {
        return parkingLotName;
    }


    public void setParkingLotName(String parkingLotName) {
        this.parkingLotName = parkingLotName;
    }


    public String getLocation() {
        return location;
    }


    public void setLocation(String location) {
        this.location = location;
    }


    public EntryPanel getEntryPanel() {
        return entryPanel;
    }


    public void setEntryPanel(EntryPanel entryPanel) {
        this.entryPanel = entryPanel;
    }


    public ExitPanel getExitPanel() {
        return exitPanel;
    }


    public void setExitPanel(ExitPanel exitPanel) {
        this.exitPanel = exitPanel;
    }


    public ArrayList<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }


    public void setParkingFloors(ArrayList<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
    }
    
    
}
