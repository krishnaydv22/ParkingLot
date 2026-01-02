package DriverClass;

import ParkingLot.ParkingSpotFactory;
import ParkingLot.ParkingSpotManager;
import Pricing.CostCalculator;
import Pricing.HourlyBased;
import enums.PaymentMode;
import enums.VehicleType;
import gates.EntryGate;
import gates.ExitGate;
import gates.Ticket;
import vehicles.Car;
import vehicles.MotorCycle;
import vehicles.Vehicle;

public class Driver {
	public static void main(String[] args) {
		
		ParkingSpotManager parkingSpotManager = ParkingSpotManager.getInstance();
		
		parkingSpotManager.addParkingSpot(ParkingSpotFactory.createParkingSpotIntance("M1", VehicleType.TWO_WHEELER));
		parkingSpotManager.addParkingSpot(ParkingSpotFactory.createParkingSpotIntance("C1", VehicleType.FOUR_WHEELER));
		
		CostCalculator costCalculator = new CostCalculator(new HourlyBased());
		parkingSpotManager.setCostCalculator(costCalculator);
		
		EntryGate entryGate = new EntryGate();
		ExitGate exitGate = new ExitGate();
		
		parkingSpotManager.setEntryGate(entryGate);
		parkingSpotManager.setExitGate(exitGate);
		
        System.out.println("=====>>> Available Spots: " + parkingSpotManager.calculateTatalAvailable());
        
        // Simulate parking
        Vehicle vehicle1 = new MotorCycle("KA-01-HH-5577");
        Ticket ticket1 = entryGate.issueTicket(vehicle1);

        Vehicle vehicle2 = new Car("MH-01-HH-1234");
        Ticket ticket2 = entryGate.issueTicket(vehicle2);
        
        exitGate.processTicket(ticket1, PaymentMode.CASH);
        exitGate.processTicket(ticket2, PaymentMode.UPI);




		
		
		

		
		
	}

}
