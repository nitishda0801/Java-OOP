package com.oops.polymorphism;

public class ObjectFactory {

	public static Object getObject(String name) {
		Object obj = null;

		if (name.equalsIgnoreCase("Product")) {
			obj = new Product();
		} else if (name.equalsIgnoreCase("Book")) {
			obj = new Book();
		} else {
			System.out.println("Invalid Object!!");

		}
		return obj;
	}

}
