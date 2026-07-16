package com.oops.inheritance.zepto.products;

public class Product {

	public long productId = 123;
	public String productName = "Jeans";
	public int productQuantity = 12;
	public double productPrice = 999.9;

	public void showProductDetails() {
		System.out.println("Product id: " + productId);
		System.out.println("Product name: " + productName);
		System.out.println("Product quantity: " + productQuantity);
		System.out.println("Product price: " + productPrice);
	}

}
