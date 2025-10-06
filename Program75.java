package com.app;

import java.awt.Button;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Program75 {

	public static void main(String[] args) {
		
		  Frame frame = new Frame("My First AWT Program");

	        // Create a button
	        Button button = new Button("Click Me");

	        // Set button position and size
	        button.setBounds(100, 100, 80, 30);

	        // Add button to frame
	        frame.add(button);

	        // Set frame size and layout
	        frame.setSize(300, 200);
	        frame.setLayout(null);
	        frame.setVisible(true);

	        // Close the window when user clicks the close button
	        frame.addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent e) {
	                frame.dispose();
	            }
	        });
	}

}
