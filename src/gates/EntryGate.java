package gates;

import java.util.Optional;

import ParkingLot.ParkingSpotManager;
import vehicles.Vehicle;

public class EntryGate {
	
	private ParkingSpotManager parkingSpotManager;
	
	public EntryGate() {
		parkingSpotManager = parkingSpotManager.getInstance();
	}
	
	public Ticket issueTicket(Vehicle vehicle) {
		
		Ticket issuedTicket = Optional.ofNullable(parkingSpotManager.ParkVehicle(vehicle))
				                .orElseThrow(() -> new RuntimeException("no abvailable spot for vehicle " + vehicle.getVehicleNumber()));
		
		  System.out.println("[+] Parking Ticket Issued: " + issuedTicket.getTicketNumber()
          + " for Vehicle " + vehicle.getVehicleNumber() + " at Spot: " + issuedTicket.getParkingSpot().getSpotId());

	        System.out.println("[+] Available Spots: " + parkingSpotManager.calculateTatalAvailable());
	        
	        return issuedTicket;


				
	}
	
}
