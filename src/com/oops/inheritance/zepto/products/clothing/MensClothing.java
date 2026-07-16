package com.oops.inheritance.zepto.products.clothing;

public class MensClothing extends ClothingProducts {
	public String fitType = "Regular fit";

	public void displayDetails() {
		System.out.println("Fit Type: " + fitType);
	}

}
