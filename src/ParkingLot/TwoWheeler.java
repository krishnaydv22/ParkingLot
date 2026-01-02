package ParkingLot;

import enums.VehicleType;
import vehicles.Vehicle;

public class TwoWheeler extends ParkingSpot{

	public TwoWheeler(String spotId) {
		super(spotId, 30);
	}

	@Override
	public void assignVehicleToParkingSpot(Vehicle vehicle) {
		
		if(!isAvailable()) {
			throw new RuntimeException("Parking spot is not available");
		}
		
		System.out.println("two wheeler parking spot "+ getSpotId() + "got accoupied by vehicle");
		setVehicle(vehicle);
		setAvailable(false);
		
	}

	@Override
	public boolean checkIfVehicleFits(VehicleType vehicleType) {
		return vehicleType == VehicleType.TWO_WHEELER;
	}

}
