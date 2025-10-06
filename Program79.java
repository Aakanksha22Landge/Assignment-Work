package com.app;

import javax.swing.JCheckBox;
import javax.swing.JFrame;

public class Program79 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame("Swing Checkbox Example");

       
        JCheckBox checkbox = new JCheckBox("I agree");

      
        checkbox.setBounds(100, 100, 150, 30);

     
        frame.add(checkbox);

      
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

}
