package com.app;

public class Program45 {

	
		// TODO Auto-generated method stub
		  int number = 10;
		     public static void staticMethod() 
			 {
				System.out.println("This is a static method.");
			 }
			 public void instanceMethod()
			 {
				System.out.println("This is an instance method.");
				System.out.println("Accessing instance variable: " + number);
			 }
		     public static void main(String[] args)
			 {
		    	 Program45.staticMethod();
		    	 Program45 obj = new Program45();
				obj.instanceMethod();
	}

}
