package com.oops.inheritance.ecom;

import java.util.*;

public class Product {

	private long productId;
	private String productName;
	protected double price;

	public void acceptDetails(Scanner scanner) {
		System.out.print("Enter Product ID: ");
		this.productId = scanner.nextInt();
		scanner.nextLine();
		System.out.print("Enter Product Name: ");
		this.productName = scanner.nextLine();
		System.out.print("Enter Price (₹): ");
		this.price = scanner.nextDouble();
		scanner.nextLine();
	}

	public void displayDetails() {
		System.out.println("Product ID : " + productId);
		System.out.println("Product Name : " + productName);
		System.out.println("Base Price : " + price);
	}

	public double calculateDiscount() {
		return price;
	}

}
