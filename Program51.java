package com.app;

public class Program51 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try {
		        System.out.println("Inside try block");
		            int result = 10 / 0; 
		        } catch (ArithmeticException e) {
		   System.out.println("Exception caught: " + e);
		        } finally {
		  System.out.println("Finally block executed");
		        }
	}

}
