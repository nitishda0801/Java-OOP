package com.oops.polymorphism.override;

//static method
class Deliverys {

	public void estimateTime(String src, String dest) {
		System.out.println("Deliverys.estimateDelivery(String src, String dest)");
	}
}

class ExpressDelivery extends Deliverys {

	public void estimateTime(String src, String dest) // static methods are hidden in child class
	{
		System.out.println("ExpressDelivery.estimateDelivery(String src, String dest)");
	}
}

class OneDayDelivery extends ExpressDelivery {
	public void estimateTime(String src, String dest) // static methods are hidden in child class
	{
		System.out.println("OneDayDelivery.estimateDelivery(String src, String dest)");
	}
}

public class Driver1 {

	public static void main(String[] args) {

		Deliverys obj = new OneDayDelivery();// parent class can refer child class object.

		// compiler--> at the compilation, it will check estimateTime() is available in
		// Deliverys class or not
		// running -> actual object is create --> OneDayDelivery class, jvm will call
		// the
		// the method of OneDayDelivery class
		obj.estimateTime("Kolkata", "Patna");

	}

}
