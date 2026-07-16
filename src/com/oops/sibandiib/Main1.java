package com.oops.sibandiib;
/*
 * Line 1 compiles fine: You are allowed to assign a value to a 
 * forward-declared variable.
   Line 2 causes a Compilation Error: If you uncomment Line 2, 
   it throws an "Illegal Forward Reference" error. 
   You are not allowed to read/print a variable in an 
   initializer block before it is explicitly declared.

	Furthermore, if you ask for the final value of x after the class loads, 
	it is 10, not 20. The block assigns 20, 
	but then static int x = 10; executes immediately 
	after and overwrites it!
 * */

public class Main1 {
	
	static {
		x=20;//Line 1
//		System.out.println(x); Line 2 //this gives compilation error
	}
	static int x=10;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(x);
	}

}
