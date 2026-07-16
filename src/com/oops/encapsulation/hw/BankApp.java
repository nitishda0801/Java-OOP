package com.oops.encapsulation.hw;

class BankAccount {
	private double accBalance = 118000;
	private String pin = "1234";

	public double getAccBalance(String enteredPin) {
		if (!pin.equals(enteredPin)) {
//			throw new IllegalArgumentException("Error: Incorrect pin");
			System.out.println("Error: Incorrect pin");
			return -1.0;

		}
		return accBalance;

	}

	public void setAccBalance(double accBalance, String enteredPin) {
		if (!pin.equals(enteredPin)) {
//			throw new IllegalArgumentException("Error: Incorrect pin");
			System.out.println("Error: Incorrect pin");

		} else {
			System.out.println("Balance deposited successfully.");
			this.accBalance = accBalance;
		}

	}

}

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BankAccount bank = new BankAccount();

		bank.setAccBalance(2000, "12345");

		bank.setAccBalance(2000, "1234");

		double balance = bank.getAccBalance("1234");
		System.out.println(balance);

	}

}
