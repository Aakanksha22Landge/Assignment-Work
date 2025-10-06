package com.app;

import java.util.LinkedHashMap;
import java.util.Map;

public class Program94 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
        Map<Integer, String> books = new LinkedHashMap<>();

        books.put(101, "Java Basics");
        books.put(102, "Python Essentials");
        books.put(103, "C++ Guide");

       
        System.out.println("Books: " + books);

        System.out.println("Book with ID 102: " + books.get(102));

     
        books.remove(103);

        System.out.println("Updated Books: " + books);
	}

}
