package com.app;

public class Program57 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runtime rs = Runtime.getRuntime();
		System.out.println("before Garbage Collection ="+rs.freeMemory());
		rs.gc();
		System.out.println("after Garbage Collection ="+rs.freeMemory());

	}

}
