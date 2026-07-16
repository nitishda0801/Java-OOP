package com.oops.inheritance.zepto.user;

import com.oops.inheritance.zepto.products.clothing.MensClothing;
import com.oops.inheritance.zepto.products.clothing.WomenClothing;

public class User {

	public static void main(String[] args) {
		
		MensClothing men = new MensClothing();
		
		System.out.println("\nMens product Details:\n");
		men.showProductDetails();
		men.showProductSize();
		men.displayDetails();
		
		System.out.println("\n\nWomens Product Details:\n");
		
		WomenClothing women = new WomenClothing();
		women.showProductDetails();
		women.showProductSize();
		women.displayDetails();
		
		
		

	}

}
