package com.oops.polymorphism;

class Product {
	private String productName;
	private String prodDesc;
	protected double price;

	public void acceptDetails() {
		System.out.println("this method will readt product basixc details like id, name, price.");
	}
}

class Book extends Product {
	private String author;
	private String genre;

	@Override
	public void acceptDetails() {
		super.acceptDetails();// this will refer to parent class
		System.out.println("this method will read the book specific details like author , genre");
	}
}

public class Driver1 {

	public static void main(String[] args) {

		Object obj = ObjectFactory.getObject("Book");

		Book b = (Book) obj;
		b.acceptDetails();

	}

}
