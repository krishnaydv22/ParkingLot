package ParkingLot;

import enums.VehicleType;
import vehicles.Vehicle;

public class FourWheeler extends ParkingSpot{

	public FourWheeler(String spotId) {
		super(spotId, 40);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void assignVehicleToParkingSpot(Vehicle vehicle) {
		if(!isAvailable()) {
			throw new RuntimeException("Parking spot is not available");
		}
		
		System.out.println("Four wheeler parking spot "+ getSpotId() + "got accoupied by vehicle");
		setVehicle(vehicle);
		setAvailable(false);		
	}

	@Override
	public boolean checkIfVehicleFits(VehicleType vehicleType) {
		// TODO Auto-generated method stub
		return vehicleType == VehicleType.FOUR_WHEELER;
	}

}
