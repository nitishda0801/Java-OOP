package com.oops.polymorphism.overloading;

class UserRegistration{
	
	public void doRegistration(String mobile,int otp) {
		System.out.println("Registraction using mobile & otp");
	}
	
	public void doRegistration(String aadhar) {
		System.out.println("Registraction using aadhar");
	}
	
	public void doRegistration(String dl,String voterId) {
		System.out.println("Registraction using dl & voterId");
	}
	
	public void doRegistration(int pin,String atm) {
		System.out.println("Registraction using pin & atm");
	}
}

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
