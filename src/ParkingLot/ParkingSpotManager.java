package ParkingLot;
	
import java.util.*;

import Pricing.CostCalculator;
import enums.VehicleType;
import gates.EntryGate;
import gates.ExitGate;
import gates.Ticket;
import vehicles.Vehicle;
	
	public class ParkingSpotManager {
		
		private static ParkingSpotManager instance;
		
		private Map<String, ParkingSpot> parkingSpots;
		private Map<Integer, Ticket> tickets;
		private EntryGate entryGate;
		private ExitGate exitGate;
		
		private CostCalculator costCalculator;
		
		private ParkingSpotManager() {
			this.parkingSpots = new HashMap<String, ParkingSpot>();
			this.tickets = new HashMap<Integer, Ticket>();
			
		}
		
		public static synchronized ParkingSpotManager getInstance() {
			if(instance == null) {
				instance = new ParkingSpotManager();
			}
			
			return instance;
		} 
		
		
		public Ticket ParkVehicle(Vehicle vehicle) {
			
			for(ParkingSpot spot : parkingSpots.values()) {
				
				if(spot.isAvailable() && spot.checkIfVehicleFits(vehicle.getVehicleType())) {
					spot.assignVehicleToParkingSpot(vehicle);
//					spot.setAvailable(false);
					Ticket ticket = generateTicket(spot, vehicle);
					return ticket;
					
				}
			}
			
			return null;
			
		}
		
		public void unParkVahicle(String spotId) {
			ParkingSpot parkingSpot = parkingSpots.get(spotId);
			if(parkingSpot != null) {
				parkingSpot.removeVehicleFromParkingSpot();
		        System.out.println("[+] Available Parking Spots: " + this.calculateTatalAvailable());


				
			}
			
		}
		
		private Ticket generateTicket(ParkingSpot spotId, Vehicle vehicle) {
			if(isFull(vehicle.getVehicleType())) {
	            throw new RuntimeException("[-] No available parking spot for vehicle: " + vehicle.getVehicleNumber());


			}
			
			Ticket ticket = new Ticket(spotId, vehicle);
			tickets.put(ticket.getTicketNumber(),ticket);
			
			return ticket;
		}
		
		public int calculateTatalAvailable() {
			return (int)parkingSpots.values().stream().filter(ParkingSpot::isAvailable).count();
		}
		
		private boolean isFull(VehicleType vehicletype) {
			return parkingSpots.values().stream().noneMatch(spot -> spot.checkIfVehicleFits(vehicletype));
			
		}
		
		 public void addParkingSpot(ParkingSpot spot) {
		        parkingSpots.put(spot.getSpotId(), spot);
		    }

		    public void removeParkingSpot(ParkingSpot spot) {
		        parkingSpots.remove(spot.getSpotId());
		    }
		    

		    public void setEntryGate(EntryGate entryGate) {
		        this.entryGate = entryGate;
		    }

		    public void setExitGate(ExitGate exitGate) {
		        this.exitGate = exitGate;
		    }

		    public CostCalculator getCostCalculator() {
		        return costCalculator;
		    }

		    public void setCostCalculator(CostCalculator costCalculator) {
		        this.costCalculator = costCalculator;
		    }



		
		
	
	}
