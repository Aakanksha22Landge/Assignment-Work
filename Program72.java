package com.app;

import java.net.URL;

public class Program72 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try {
	            // Create a URL object
	            URL url = new URL("https://www.example.com");

	            // Print different parts of the URL
	            System.out.println("Protocol: " + url.getProtocol());
	            System.out.println("Host: " + url.getHost());
	            System.out.println("Port: " + url.getPort()); // -1 if not set
	            System.out.println("File: " + url.getFile());
	            System.out.println("Full URL: " + url.toString());
	        } catch (Exception e) {
	            System.out.println("Invalid URL");
	        }
	}

}
