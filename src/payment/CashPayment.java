package payment;

public class CashPayment extends Payment{

	public CashPayment(double amount) {
		super(amount);
	}

	@Override
	public boolean processPament() {
		 System.out.println("\n[+] Paid $" + amount + " in Cash.");
	        return true;

	}
	
	

}
