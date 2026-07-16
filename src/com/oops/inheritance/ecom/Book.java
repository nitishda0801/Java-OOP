package com.oops.inheritance.ecom;

import java.util.Scanner;

public class Book extends Product {

	private String author;
	private String genre;

	@Override
	public void acceptDetails(Scanner scanner) {
		super.acceptDetails(scanner);
		System.out.print("Enter Author Name: ");
		this.author = scanner.nextLine();
		System.out.print("Enter Genre: ");
		this.genre = scanner.nextLine();
	}

	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Author : " + author);
		System.out.println("Genre : " + genre);
	}

	@Override
	public double calculateDiscount() {
		// Flat 5% discount on every book
		return this.price * 0.95;
	}
}
