package com.oops.polymorphism.override;

class Customer {

	private void showDetails() {// private method can't be override
		System.out.println("private method");
	}
	
	public final void checkCustomerInfo() {//this method we can call from outside the class based on access modifier
		System.out.println("final method cann't be override");
	}

	// this method can reused in child classes or if child class
	// want to modify functionalities of this method, they are free to do so..
	public void calculatePrice() {
		System.out.println("Calculating price for general customer");//biz logic for gold customer
	}
}

class GoldCustomer extends Customer {

	@Override //extra check
	public void calculatePrice() {//need to follow rules & regulations
		System.out.println("Calculating price for Gold customer");//biz logic for gold customer
	}
}

public class Driver {

	public static void main(String[] args) {

		Customer customer;

		customer = new Customer();
		customer.calculatePrice();

		customer = new GoldCustomer();
		customer.calculatePrice();

	}

}
