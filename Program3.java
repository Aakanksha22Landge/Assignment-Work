package com.app;

public class Program3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Number of arguments: " + args.length);
        
	     for (int i = 1; i < args.length; i++) 
	     {
	            System.out.println("Argument " + (i + 1) + ": " + args[i]);
	     }
	}

}
