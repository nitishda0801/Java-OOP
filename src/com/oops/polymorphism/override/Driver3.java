package com.oops.polymorphism.override;
/*Parent class method return-type-> Object. then child class method 
 * return type can be-> Object, String, Integer, Double,Boolean,Float,Long etc.
 * 
 * 
 * return type of child class method must be same as parent class method return-type or 
 * child of parent method return-type.
 * */

class Post {

	public Object fetchPostDetails(String str) {
		return str;
	}
}

class SpeedPost extends Post {
	public String fetchPostDetails(String str) {
		return str;
	}
}

public class Driver3 {

	public static void main(String[] args) {
		System.out.println("practice covariant retur type.");
	}

}
