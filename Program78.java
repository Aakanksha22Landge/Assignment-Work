package com.app;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Program78 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 JFrame frame = new JFrame("Swing Example");

	       
	        JButton button = new JButton("Click Me");

	    
	        button.setBounds(100, 100, 100, 40);

	      
	        frame.add(button);

	   
	        frame.setSize(300, 200);
	        frame.setLayout(null);
	        frame.setVisible(true);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

}
