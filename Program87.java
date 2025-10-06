package com.app;

import java.util.LinkedList;

public class Program87 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> cities = new LinkedList<>();

   
        cities.add("Mumbai");
        cities.add("Pune");
        cities.add("Delhi");

        System.out.println("Cities: " + cities);

       
        System.out.println("First city: " + cities.getFirst());

       
        cities.remove("Pune");

     
        System.out.println("Updated Cities: " + cities);
	}

}
