package com.app;

import java.util.Hashtable;

public class Program96 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Hashtable<Integer, String> employees = new Hashtable<>();

	       employees.put(1, "Alice");
	        employees.put(2, "Bob");
	        employees.put(3, "Charlie");

	     
	        System.out.println("Employees: " + employees);

	     
	        System.out.println("Employee with ID 2: " + employees.get(2));

	      
	        employees.remove(3);

	       
	        System.out.println("Updated Employees: " + employees);
	}

}
