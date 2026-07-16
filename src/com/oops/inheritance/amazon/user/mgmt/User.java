package com.oops.inheritance.amazon.user.mgmt;

public class User extends UserMgmt{

	public static void main(String[] args) {

		User user = new User();
		
		//class User is reusing the properties of parent class UserMgmt
		
		System.out.println(user.location);
		System.out.println(user.type);
		user.doSomething();

	}

}
