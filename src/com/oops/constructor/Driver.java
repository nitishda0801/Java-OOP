package com.oops.constructor;

/**
 * Note: Inside constructor this() & super() together is not allowed!!.
 */
class Account {
	public Account() {
		super();// call parent constructor;
		System.out.println("inside constructor!!!");
	}
}

public class Driver {

	public static void main(String[] args) {

		Account acc = new Account();// when account obj created, default constructor get automatically called!

	}

}
