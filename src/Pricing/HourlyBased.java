package Pricing;

import gates.Ticket;

public class HourlyBased implements PricingStrategy{
	 private static final Double TWO_WHEELER_COST_PER_HOUR = 5.0;
	    private static final Double FOUR_WHEELER_COST_PER_HOUR = 7.0;


	@Override
	public double calculateTicketCost(Ticket ticket) {
		double total = ticket.getParkingTimeInHours();
		
		return switch(ticket.getVehicle().getVehicleType()) {
		case TWO_WHEELER -> ticket.getParkingSpot().getBasePrice() + total *  TWO_WHEELER_COST_PER_HOUR;
		case FOUR_WHEELER -> ticket.getParkingSpot().getBasePrice() + total * FOUR_WHEELER_COST_PER_HOUR;
		
		
		};
		
		
		
		
		
	}

}
