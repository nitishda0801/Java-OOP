package com.oops.sibandiib;

/*
  	Order of execution of SIB & IIB blocks
	1. SIB-parent
	2. SIB-child
	3. IIB-parent
	4. Constructor-Parent
	5. IIB-child
	6. Constructor-child
	method()--parent //order will be based on calling after obj creation
	method()--child //order will be based on calling after obj creation
 */
class Parent {

	static {// sib
		System.out.println("1. SIB-parent");
	}
	{// iib
		System.out.println("3. IIB-parent");
	}

	public Parent() {
		System.out.println("4. Constructor-Parent");
	}

	public void doSomethingParent() {// order will be based on calling after obj creation
		System.out.println("method()--parent");
	}

}

class Child extends Parent {

	static {// sib
		System.out.println("2. SIB-child");
	}
	{// iib
		System.out.println("5. IIB-child");
	}

	public Child() {
		System.out.println("6. Constructor-child");
	}

	public void doSomethingChild() {// order will be based on calling after obj creation
		System.out.println("method()--child");
	}
}

public class Driver {

	public static void main(String[] args) {

		Child ch = new Child(); //1st object
		ch.doSomethingParent();// 7
		ch.doSomethingChild();// 8
		
		Child ch1 = new Child(); //2nd object
		

	}

}
