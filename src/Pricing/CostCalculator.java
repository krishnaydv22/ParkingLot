package Pricing;

import gates.Ticket;

public class CostCalculator {
	
	private PricingStrategy pricingStrategy;
	
	public CostCalculator(PricingStrategy pricingStrategy) {
		this.pricingStrategy = pricingStrategy;
	}
	
	public double calculateTicketCost(Ticket ticket) {
		return this.pricingStrategy.calculateTicketCost(ticket);
	}
	
	

}
