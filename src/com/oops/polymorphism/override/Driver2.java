package com.oops.polymorphism.override;

class Delivery {

	public Post doDeliver() {
		System.out.println("Will deliver in one week");
		return new Post();
	}
}

class OneDayDelovery extends Delivery {

	public SpeedPost printDocument() {// access-modifier should equal or wider than parent class access-nodifier
		System.out.println("Will deliver in one week");

//		return new Post(); //either same or child of parent return type.

		return new SpeedPost(); // it will also valid
	}
}

public class Driver2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
