package com.app;

public class Program6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        int a = 5;
        int b = 10;

        System.out.println("Before swapping:");
        System.out.println("a = " + a + ", b = " + b);

        
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:");
        System.out.println("a = " + a + ", b = " + b);

	}

}
