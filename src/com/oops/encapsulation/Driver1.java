package com.oops.encapsulation;

import java.util.*;

class Company {

	private List<String> employees;

	public Company(List<String> employees) {
		this.employees = employees;
	}

	public List<String> getEmployees() {
		return this.employees;
	}

	public void setEmployees(List<String> employees) {
		this.employees = employees;
	}

}

public class Driver1 {

	public static void main(String[] args) {

		List<String> emps = new ArrayList<>();
		emps.add("Nitish Kumar");
		emps.add("Ramesh Kumar");
		emps.add("Prem Kumar");

		Company cmp = new Company(emps);

		List<String> res = cmp.getEmployees();//using getter method
		System.out.println("Before modifying data : " + res);

//		res.clear();
//		
//		System.out.println("After modifying content: " + cmp.getEmployees());

	}

}
