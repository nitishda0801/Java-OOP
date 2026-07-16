package com.oops.polymorphism.cw;

class ProcessPayment{
	public void pay(int amount) {
		System.out.println("Pay by cash.... by default");
	}
	
	public void pay(String cardNo,int pin,int amount) {
		System.out.println("Pay by creditcard....");
	}
	
	public void pay(int amount,String cardNo, int pin) {
		System.out.println("Pay by DebitCard....!!");
	}
	
	public void pay(String pin,int amount) {
		System.out.println("Pay by UPI!!");
	}
	public void pay(int amount, int pin) {
		System.out.println("Pay by wallet!!!");
	}
	
}

public class User {

	public static void main(String[] args) {
		
		ProcessPayment payment = new ProcessPayment();
		payment.pay(10000);
		payment.pay(10000,123);
		payment.pay(10000,"1234",1234);

	}

}
