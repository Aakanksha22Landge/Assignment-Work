package com.app;

import java.util.LinkedHashSet;

public class Program90 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 LinkedHashSet<String> animals = new LinkedHashSet<>();

	        // Add elements to the set
	        animals.add("Dog");
	        animals.add("Cat");
	        animals.add("Elephant");
	        animals.add("Dog"); // Duplicate, will be ignored

	        // Print the set
	        System.out.println("Animals: " + animals);

	        // Check if an element exists
	        System.out.println("Contains Cat? " + animals.contains("Cat"));

	        // Remove an element
	        animals.remove("Elephant");

	        // Print updated set
	        System.out.println("Updated Animals: " + animals);
	}

}
