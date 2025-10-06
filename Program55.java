package com.app;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Program55 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Date date = new Date(); 
		    SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		        String formattedDate = formatter.format(date);

		      System.out.println( formattedDate);
	}

}
