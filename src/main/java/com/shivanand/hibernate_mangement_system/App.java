package com.shivanand.hibernate_mangement_system;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
	public static SessionFactory factory = null;
	static final Scanner scan = new Scanner(System.in);
	
	static {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
	public void addEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter name, salary,department");
		Employee employee = new Employee(scan.next(),scan.nextInt(),scan.next());
		session.persist(employee);
		transaction.commit();
		session.close();
	} 	 
	
	public Employee getEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter Id to featch the details.....");
		Employee reff = session.get(Employee.class, scan.nextInt());
		System.out.println(reff);
		transaction.commit();
		session.close();
		return reff;
	}
	
	public void deleteEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter ID to delete details");
		Employee reff = getEmployee();
		if (reff != null) {
			session.remove(reff);
		} else {
			System.out.println("Invalied id please try again");
		}
		transaction.commit();
		session.close();
		
	}
	
	public void updateEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter ID to featch....details");
		Employee reff = getEmployee();
		System.out.println("Enter 1 to update Name");
		System.out.println("Enter 2 to update Salary");
		System.out.println("Enter 3 to update Department");
		
		int choice = scan.nextInt();
		
		switch (choice) {
		case 1: 
			System.out.println("Enter new name");
			String name = scan.next();
			reff.setName(name);
			reff = session.merge("Employee",reff);
			System.out.println(reff);
			transaction.commit();
			session.close();
			factory.close();
			break;

		case 2: 
			System.out.println("Eneter updated salary");
			int salary = scan.nextInt();
			reff.setSalary(salary);
			reff = session.merge("Emeployee",reff);
			System.out.println(reff);
			session.close();
			factory.close();
			break;
		
		case 3:
			System.out.println("Enter to change the Department..");
			String department = scan.next();
			reff.setDepartment(department);
			reff = session.merge("Employee",reff);
			System.out.println(reff);
			session.close();
			factory.close();
			break;
		default:
			System.out.println("Wrong choice try again ");
			updateEmployee();
			break;
		}
	}
    public static void main( String[] args ) {
  
    	App app = new App();
    	System.out.println("Welcome to Employee management System");
    	
    	while(true) {
    	System.out.println("Our Menu");
    	System.out.println("Press 1 to view Employee");
    	System.out.println("Press 2 to Add new Employee");
    	System.out.println("Press 3 to Delete Employee Details");
    	System.out.println("Press 4 to Update Employee Details");
    	
    	int choise = scan.nextInt();
    	
    	switch (choise) {
		case 1:app.getEmployee();
			
			break;
		case 2:app.addEmployee();
			break;
			
		case 3:app.deleteEmployee();
			break;
		
		case 4:app.updateEmployee();
			break;
		default:System.out.println("Thank you for using Employee Management System");
		System.err.println("Danyavadagalu");
	
			return;
		}
    }
    }
}
