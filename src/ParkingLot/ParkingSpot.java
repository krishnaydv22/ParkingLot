package ParkingLot;

import vehicles.Vehicle;
import enums.VehicleType;


public abstract class ParkingSpot {
	
	private String spotId;
	private boolean isAvailable;
	private long basePrice;
	
	private Vehicle vehicle;
	
	public ParkingSpot(String spotId, long basePrice) {
		
		this.spotId = spotId;
		this.basePrice = basePrice;
		this.isAvailable = true;
	}
	
	
	public abstract void assignVehicleToParkingSpot(Vehicle vehicle);
	public abstract boolean checkIfVehicleFits(VehicleType vehicleType);
	
	public void removeVehicleFromParkingSpot() {
		if(!isAvailable && vehicle != null) {
			System.out.println("parking spot " + spotId + " freed");
			isAvailable = true;
			vehicle = null;
		}
	}
	
	
	  // getters and setters
    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getBasePrice() {
        return basePrice;
    }

  

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }



}
