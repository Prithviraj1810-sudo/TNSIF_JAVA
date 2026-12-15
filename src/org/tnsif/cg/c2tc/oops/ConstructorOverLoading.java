package org.tnsif.cg.c2tc.oops;

class Employee5 {
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	// Default constructor
	Employee5() {
	}
	
	// Constructor with 2 parameters
	Employee5(int employeeId, String employeeName) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}
	
	// Constructor with 3 parameters
	Employee5(int employeeId, String employeeName, String department) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
	}

	// Constructor with 4 parameters
	Employee5(int employeeId, String employeeName, String department, double salary) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
		this.salary = salary;
	}
	
	void displayDetails() {
		System.out.println("EmployeeID: " + employeeId);
		System.out.println("Employee Name: " + employeeName);
		System.out.println("Department: " + department);
		System.out.println("Salary: " + salary);
		System.out.println("--------");
	}
}

public class ConstructorOverLoading {

	// Static method declared at the class level (outside main)
	static void employee(Employee5 e) {
		e.displayDetails();
	}

	public static void main(String[] args) {
		Employee5 emp1 = new Employee5();
		employee(emp1);
		
		Employee5 emp2 = new Employee5(101, "Lokesh", "Sales");
		employee(emp2);
		
		Employee5 emp3 = new Employee5(102, "Hema");
		employee(emp3);
		
		Employee5 emp4 = new Employee5(103, "Sushma", "HR", 34000.0);
		employee(emp4);
	}
}
