package com.oops.encapsulation.phonepe;

public class PhonePeUser {

	public static void main(String[] args) {

		UserPhonePeAccount acc = new UserPhonePeAccount(1000, "nks");

		int balance = acc.getBalance("1234");

		System.out.println("Account current balance: " + balance);

		String username = acc.getUsername("1234");
		System.out.println("Curret username: " + username);

	}

}
