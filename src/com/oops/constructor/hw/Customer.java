package com.oops.constructor.hw;

class Bank {
	private String bankName;

	public Bank(String bankName) {
		this.bankName = bankName;
	}

	public String getBankName() {
		return bankName;
	}

}

public class Customer extends Bank {

	private String customerName;

	public Customer(String bankName, String customerName) {
		super(bankName);
		this.customerName = customerName;
	}

	public static void main(String[] args) {

		Customer cus = new Customer("HDFC", "nks");

		System.out.println(cus.getBankName());
		System.out.println(cus.customerName);

		Customer cus1 = new Customer("ICICI", "ramu kaka");

		System.out.println(cus1.getBankName());
		System.out.println(cus1.customerName);

	}

}
