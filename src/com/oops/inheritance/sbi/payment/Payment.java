package com.oops.inheritance.sbi.payment;

public class Payment {
	private String transactionId;
	private double amount;

	public void processPayment() {
		System.out.println("Processing payment of " + amount);
	}

}

/*Multi-level Inheritance.
 * Payment--> CardPayment--->CreditCardPayment,DebitCardPayment
 * 
 */
