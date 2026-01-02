package gates;

import java.time.LocalDate;
import java.time.LocalTime;

import ParkingLot.ParkingSpotManager;
import enums.PaymentMode;
import payment.Payment;
import payment.PaymentFactory;

public class ExitGate {
	
	private ParkingSpotManager parkingSpotManager;
	
	public ExitGate() {
		parkingSpotManager = parkingSpotManager.getInstance();
	}
	
	public void processTicket(Ticket ticket, PaymentMode paymentMode) {
		 
		ticket.setExitTime(LocalTime.now());
		 double amounttoPay = parkingSpotManager.getCostCalculator().calculateTicketCost(ticket);
		 
		 ticket.setParkingFee(amounttoPay);
		 
		 Payment payment = PaymentFactory.getPaymentInstance(paymentMode, amounttoPay);
		 ticket.setPayment(payment);
		 
		 payment.processPament();
		 
	      System.out.println("[+] Ticket " + ticket.getTicketNumber() + " processed. Cost: $" + amounttoPay);
	      
	      parkingSpotManager.unParkVahicle(ticket.getParkingSpot().getSpotId());

		  
		 
		 
		 
	}

}
