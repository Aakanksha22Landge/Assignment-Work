package com.app;

public class Program44 {

	static {
		System.out.println("Static block is executed before main method.");
		}
		}
		
		class StaticBlock {
		public static void main(String[] args) {
		System.out.println("You are using Windows_NT operating system.");
		}
		static {
		String os = System.getenv("OS");
		if (os.equals("Windows_NT") != true) {
		System.exit(1);
		}
		}
		}
	


