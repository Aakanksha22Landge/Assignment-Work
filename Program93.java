package com.app;

import java.util.HashMap;
import java.util.Map;

public class Program93 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Map<Integer, String> students = new HashMap<>();

	       
	        students.put(1, "Alice");
	        students.put(2, "Bob");
	        students.put(3, "Charlie");

	        
	        System.out.println("Students: " + students);

	     
	        System.out.println("Student with ID 2: " + students.get(2));

	        
	        students.remove(3);

	        System.out.println("Updated Students: " + students);
	}

}
