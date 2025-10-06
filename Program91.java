package com.app;

import java.util.TreeSet;

public class Program91 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   TreeSet<String> countries = new TreeSet<>();

	        
	        countries.add("India");
	        countries.add("USA");
	        countries.add("Germany");
	        countries.add("India"); // Duplicate, will be ignored

	        
	        System.out.println("Countries: " + countries);

	        System.out.println("Contains USA? " + countries.contains("USA"));

	        
	        countries.remove("Germany");

	    
	        System.out.println("Updated Countries: " + countries);
	}

}
