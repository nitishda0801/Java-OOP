package com.oops.inheritance.ecom;

import java.util.*;

public class Clothing extends Product {

	private String size;
	private String color;
	
	@Override
    public void acceptDetails(Scanner scanner) {
        super.acceptDetails(scanner);
        System.out.print("Enter Size (e.g., M, L, XL, XXL): ");
        this.size = scanner.nextLine();
        System.out.print("Enter Color: ");
        this.color = scanner.nextLine();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Size : " + size);
        System.out.println("Color : " + color);
    }

    @Override
    public double calculateDiscount() {
        // 20% discount if price is > ₹2,000
        if (this.price > 2000) {
            return this.price * 0.80;
        }
        return this.price;
    }
}
