package com.app;

import java.awt.Choice;
import java.awt.Frame;

public class Program77 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Frame frame = new Frame("AWT Dropdown Example");

       
        Choice dropdown = new Choice();

     
        dropdown.add("Option 1");
        dropdown.add("Option 2");
        dropdown.add("Option 3");

        
        dropdown.setBounds(100, 100, 100, 30);

        frame.add(dropdown);

        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setVisible(true);

       
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                frame.dispose();
            }
        });
	}

}
