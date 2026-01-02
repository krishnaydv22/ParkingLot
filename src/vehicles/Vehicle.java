package vehicles;

import enums.VehicleType;
import gates.Ticket;

public abstract class Vehicle {
	
	private final String vehicleNumber;
	private VehicleType vehicleType;
	private Ticket ticket;
	
	public Vehicle(String vehicleNumber,VehicleType vehicleType) {
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
	}
	
	public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void assignTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

	
	
	
	
	
	
	

	
	
	
	
	

}
