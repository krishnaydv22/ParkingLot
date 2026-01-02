package payment;

import enums.PaymentMode;

public class PaymentFactory {
	
	public static Payment getPaymentInstance(PaymentMode paymenttype, double amount) {
		
		 return switch (paymenttype) {
         case CASH -> new CashPayment(amount);
         case UPI -> new UPI(amount);
         default -> throw new IllegalArgumentException("Invalid payment type");
     };

	}

}
