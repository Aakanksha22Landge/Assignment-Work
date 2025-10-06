package com.app;

public class Program59 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try {
	            Runtime.getRuntime().exec("notepad");
	            System.out.println("Notepad opened.");
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	}

}
