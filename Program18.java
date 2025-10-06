package com.app;

public class Program18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a=Integer.parseInt(args[0]);
	        
	        for(int i=1;i<a;i++)
	        {
	            for(int j=i;j<a;j++)
	            {
	            
	               System.out.print(" ");
	            }
	        
	            for(int k=1;k<=(2*i-1);k++)
	            {
	            System.out.print("*");
	            }
	        System.out.println();
	    }
	}

}
