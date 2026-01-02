package ParkingLot;

import enums.VehicleType;
import vehicles.Vehicle;

public class ParkingSpotFactory {
	
  public static ParkingSpot createParkingSpotIntance(String spotId , VehicleType type) {
	  
	 switch(type) {
	 
	 case TWO_WHEELER:{
		 return new TwoWheeler(spotId);
	 }
	 
	 case FOUR_WHEELER: {
		 return new FourWheeler(spotId);

	 }
	 default : {
		 throw new IllegalArgumentException("not this type");
	 }
	 }
	  
	  
  }		
	
	
	
	

}
