package com.oops.polymorphism;

class Employee {
}

class Manager extends Employee { // Manager IS-A relation with Employee
}

public class Driver {

	public static void main(String[] args) {

		Manager m1 = new Manager();

		// up-casting,(Employee)--> not needed, by default will work.
		Employee e = (Employee) new Manager();// super/parent can refer child class object

		// child class refer the parent class object, here down type-casting is needed.
		Manager mrgr = (Manager) new Employee();// down-casting

	}

}
