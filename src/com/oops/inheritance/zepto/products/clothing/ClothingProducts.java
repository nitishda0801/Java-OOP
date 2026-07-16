package com.oops.inheritance.zepto.products.clothing;

import com.oops.inheritance.zepto.products.Product;

public class ClothingProducts extends Product {
	public String size = "M";
	public String material = "Cotton";

	public void showProductSize() {
		System.out.println("Product size: " + size);
		System.out.println("Product matrial: " + material);
	}

}
