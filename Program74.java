package com.app;

import java.awt.Button;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Program74 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Frame frame = new Frame("My First AWT Program");

	      
	        Button button = new Button("Click Me");

	       
	        button.setBounds(100, 100, 80, 30);

	       
	        frame.add(button);

	 
	        frame.setSize(300, 200);
	        frame.setLayout(null);
	        frame.setVisible(true);

	      
	        frame.addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent e) {
	                frame.dispose();
	            }
	        });
	}

}
