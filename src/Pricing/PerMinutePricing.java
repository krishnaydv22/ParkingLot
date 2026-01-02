package Pricing;

import gates.Ticket;

public class PerMinutePricing implements PricingStrategy{
	 private static final Double TWO_WHEELER_COST_PER_HOUR = 0.75;
	 private static final Double FOUR_WHEELER_COST_PER_HOUR = 1.0;


	@Override
	public double calculateTicketCost(Ticket ticket) {
	double total = ticket.getParkingTimeInHours();
		
		return switch(ticket.getVehicle().getVehicleType()) {
		case TWO_WHEELER -> ticket.getParkingSpot().getBasePrice() + total *  TWO_WHEELER_COST_PER_HOUR;
		case FOUR_WHEELER -> ticket.getParkingSpot().getBasePrice() + total * FOUR_WHEELER_COST_PER_HOUR;
		
	};
	}
}
	
	


