package com.oops.encapsulation.phonepe;

public class UserPhonePeAccount {
	private static String pin = "1234";
	private int balance;
	private String username;

	public UserPhonePeAccount(int balance, String username) {
		this.balance = balance;
		this.username = username;

	}

	public int getBalance(String enteredPIn) {
		if (!verifyPin(enteredPIn)) {
			System.out.println("Incorrect pin or Insufficient fund!");
			return -1;
		}
		return balance;
	}

	public void setBalance(int depositBanalce, String enteredPIn) {
		if (!verifyPin(enteredPIn) && depositBanalce < 0) {
			System.out.println("Incorrect pin or Insufficient fund!");

		} else {
			this.balance = depositBanalce;
		}

	}

	public String getUsername(String enteredPIn) {
		if (!verifyPin(enteredPIn)) {
			System.out.println("Incorrect pin!!");
			return null;
		} else {
			return username;
		}
	}

	public void setUsername(String username, String enteredPIn) {
		if (!verifyPin(enteredPIn)) {
			System.out.println("Incorrect pin!!");

		} else {
			this.username = username;
		}

	}

	private boolean verifyPin(String enteredPIn) {
		return enteredPIn.equals(pin);
	}

}
