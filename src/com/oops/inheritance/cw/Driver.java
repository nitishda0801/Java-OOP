package com.oops.inheritance.cw;

class User {
	protected String name;
	protected String email;

}

class AdminUser extends User {

}

class CustomerUser extends User {

}

public class Driver {

	public static void main(String[] args) {

		User user = new User();
		System.out.println(user.name);// can't access if access modifier is private

		AdminUser admin = new AdminUser();
		System.out.println(admin.name);

		CustomerUser customer = new CustomerUser();
		System.out.println(customer.name);

	}

}
