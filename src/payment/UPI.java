package payment;

public class UPI extends Payment{

	public UPI(double amount) {
		super(amount);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean processPament() {
		 System.out.println("\n[+] Paid $" + amount + " in UPI.");
	        return true;
	}
	
	

}
