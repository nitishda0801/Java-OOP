package com.oops.inheritance.ecom;

import java.util.*;

public class ProductMgmt {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Product product;
		System.out.println("\nSelect Product Type for Product below");
		System.out.println("1. Electronics\n2. Clothing\n3. Book");
		System.out.print("Enter your choice (1-3): ");
		int choice = scanner.nextInt();

		switch (choice) {
		case 1 -> product = new Electronics();
		case 2 -> product = new Clothing();
		case 3 -> product = new Book();
		default -> {
			System.out.println("Invalid Category. Defaulting to general Product.");
			product = new Product();
		}
		}

		product.acceptDetails(scanner);

		System.out.println("\n--------------Check out Details----------------------");

		product.displayDetails();
		double finalPrice = product.calculateDiscount();
		System.out.println("Final Price   : " + finalPrice);

		scanner.close();
	}

}

/*
Problem Statement: E-Commerce Product Management using Inheritance

An e-commerce company sells different types of products such as Electronics, Clothing, and Books. All products share some common information, but each product type also has its own unique properties.

Implement the following using Inheritance:

Parent Class: Product

Create a class Product with the following attributes:
	•	productId
	•	productName
	•	price

Methods:
	•	acceptDetails() – Read product details from the user.
	•	displayDetails() – Display product details.
	•	calculateDiscount() – Return the final price after discount (default: no discount).

Child Class 1: Electronics

Additional attributes:
	•	brand
	•	warrantyYears

Discount Rule:
	•	Apply a 10% discount if the price is greater than ₹50,000.

Child Class 2: Clothing

Additional attributes:
	•	size
	•	color

Discount Rule:
	•	Apply a 20% discount if the price is greater than ₹2,000.

Child Class 3: Book

Additional attributes:
	•	author
	•	genre

Discount Rule:
	•	Apply a 5% discount on every book.

Tasks
	1.	Create the Product parent class.
	2.	Create Electronics, Clothing, and Book child classes by extending Product.
	3.	Override the calculateDiscount() method in each child class.
	4.	Accept details for multiple products.
	5.	Display all product details along with the final price after applying the discount
*/
