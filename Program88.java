package com.app;

import java.util.ArrayList;
import java.util.List;

public class Program88 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<String> names = new ArrayList<>();

	      
	        names.add("Alice");
	        names.add("Bob");
	        names.add("Charlie");

	        
	        System.out.println("Names: " + names);

	    
	        System.out.println("First name: " + names.get(0));

	    
	        names.remove("Bob");

	      
	        System.out.println("Updated Names: " + names);
	}

}
