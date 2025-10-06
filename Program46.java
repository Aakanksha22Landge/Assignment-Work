package com.app;

public class Program46 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HelperClass helper = new HelperClass();
		helper.sayHello();
        MathUtility math = new MathUtility();
		System.out.println("Sum: " + math.add(5, 3));
	}
		
}
class HelperClass 
{
   public void sayHello()
   {
     System.out.println("Hello from HelperClass!");
   }
}
class MathUtility
{
  public int add(int a, int b) 
  {
	 return a + b;
  }
	}


