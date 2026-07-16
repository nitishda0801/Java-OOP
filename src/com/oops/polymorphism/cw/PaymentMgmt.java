package com.oops.polymorphism.cw;

class Payment {
	public void processPayment(int amount) {
		System.out.println("processing payment of: " + amount);
	}
}

class UPIPayment extends Payment {

	@Override
	public void processPayment(int amount) {
		System.out.println("processing payment of: " + amount + " with UPI");
	}
}

class CCPay extends Payment {
	@Override
	public void processPayment(int amount) {
		System.out.println("processing payment of: " + amount + " with Cards");
	}
}

public class PaymentMgmt {

	public static void main(String[] args) {

		Payment payment = new Payment();
		payment.processPayment(99999);
		payment = new UPIPayment();
		payment.processPayment(99999);
		
		payment = new CCPay();
		payment.processPayment(99999);
		

	}

}
