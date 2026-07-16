package com.oops.encapsulation;

class ATM {
	private double balance = 1000.0;
	private String pin = "1234";
	
	public void withdraw(double balancetoWithdraw, String enteredPin) {
		
		System.out.println("Current balance: "+balance);
		
		if(pin.endsWith(enteredPin) && balancetoWithdraw<=balance) {
			
			balance-=balancetoWithdraw;
			System.out.println("Balance post withdrawn: "+balance);
			
		}else {
			System.out.println("Erroe: Incorrect pin or Insufficient fund!");
		}
	}
	
public void deposit(double depositBalance, String enteredPin) {
		
		System.out.println("Current balance: "+balance);
		
		if(pin.endsWith(enteredPin) && depositBalance>0) {
			
			balance+=depositBalance;
			System.out.println("Balance post Deposited: "+balance);
			
		}else {
			System.out.println("Error: Incorrect pin or Invalid Amount");
		}
	}
}

public class User{
	
	public static void main(String[] args) {
			
			ATM atm = new ATM();
			atm.withdraw(10000, "1234");
			atm.withdraw(1000, "1234");
			atm.deposit(10000, "1234");
			atm.deposit(-10000, "1234");
		}
}
