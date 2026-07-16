package com.oops.constructor.cw;
class Company{
	private String companyName;

	public Company(String companyName) {
		super();
		this.companyName = companyName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	
}
class Employee extends Company{
	
	private String empName;
	private String dept;

	public Employee(String companyName,String empName, String dept) {
		super(companyName);
		this.empName = empName;
		this.dept = dept;
		
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}
	
	
}
public class Driver {

	public static void main(String[] args) {
		
		Employee emp = new Employee("TCS", "nks", "IT");
		
		System.out.println("-----:Employee Details:---");
		System.out.println("Company: "+emp.getCompanyName());
		System.out.println("Emp Name: "+emp.getEmpName());
		System.out.println("Dept: "+emp.getDept());

	}

}
