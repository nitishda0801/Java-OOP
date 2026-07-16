package com.oops.encapsulation;

class BankAccount{
	private double balance;
	
	public BankAccount(double balance) {
		this.balance=balance;
	}
	
	public double getBalance() {
		return this.balance;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Deposited: "+amount);
		}else {
			System.out.println("Invalid amount !!!");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
			System.out.println("Withdrawn: "+amount);
		}else {
			System.out.println("Insufficienet funds or Invalid amount !!!");
		}
	}
}
public class Driver {

	public static void main(String[] args) {
		
		BankAccount acc = new  BankAccount(12000.00);
		System.out.println(acc.getBalance());
		acc.deposit(2000);
		System.out.println(acc.getBalance());
		acc.withdraw(1000);
		System.out.println(acc.getBalance());
		
		acc.withdraw(-1000);
		
		
		

	}

}
