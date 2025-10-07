package com.shivanand.hibernate_mangement_system;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "employee")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int EmployeeID;
	@Column
	String name;
	@Column
	int salary;
	@Column
	String department;
	
	public Employee() {
		
	}

	//generate the constructor using the field 
	public Employee(int employeeID, String name, int salary, String department) {
		super();
		EmployeeID = employeeID;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	//generate the constructor using the fled (except aEmployee Id)
	public Employee(String name, int salary, String department) {
		super();
		this.name = name;
		this.salary = salary;
		this.department = department;
	}

	//generate the setters and getters
	public int getEmployeeID() {
		return EmployeeID;
	}

	public void setEmployeeID(int employeeID) {
		EmployeeID = employeeID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [EmployeeID=" + EmployeeID + ", name=" + name + ", salary=" + salary + ", department="
				+ department + "]";
	}
	
}
