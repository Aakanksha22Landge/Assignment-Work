package com.app;

public class Program98 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] numbers = {
	            {1, 2},
	            {3, 4},
	            {5, 6}
	        };

	        
	        System.out.println("2D Array elements:");
	        for (int i = 0; i < numbers.length; i++) {
	            for (int j = 0; j < numbers[i].length; j++) {
	                System.out.print(numbers[i][j] + " ");
	            }
	            System.out.println(); 
	        }

	     
	        System.out.println("Element at row 2, column 1: " + numbers[1][0]);
	}

}
