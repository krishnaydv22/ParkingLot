package Pricing;

import gates.Ticket;

public interface PricingStrategy {
	
	public double calculateTicketCost(Ticket ticket);
	
	

}
