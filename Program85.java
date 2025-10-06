package com.app;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Program85 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
           
            SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");

            
            String dateString = "04-10-2025";

            Date date = formatter.parse(dateString);

            
            System.out.println("Converted Date: " + date);
        } catch (Exception e) {
            System.out.println("Invalid date format!");
        }
	}

}
