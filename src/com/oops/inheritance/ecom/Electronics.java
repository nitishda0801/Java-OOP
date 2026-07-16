package com.oops.inheritance.ecom;

import java.util.*;

public class Electronics extends Product {

	private String brand;
	private int warrantyYears;

	@Override
	public void acceptDetails(Scanner scanner) {
		super.acceptDetails(scanner);// reading the basic product details
		System.out.print("Enter Brand Name: ");
		this.brand = scanner.nextLine();
		System.out.print("Enter Warranty Period (in Years): ");
		this.warrantyYears = scanner.nextInt();
		scanner.nextLine();
	}

	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Brand : " + brand);
		System.out.println("Warranty : " + warrantyYears + " Years");
	}

	@Override
	public double calculateDiscount() {
		// 10% discount for price is > ₹50,000
		if (this.price > 50000) {
			return this.price * 0.90;
		}
		return this.price;
	}
}
