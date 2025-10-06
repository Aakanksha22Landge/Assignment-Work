package com.app;

public class Program26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int num = 500; 
          boolean isPrime = true;

  if (num <= 1) 
  {
      isPrime = false;
  } 
  else
  {
      for (int i = 2; i <= num/2; i++) 
      {
          if (num % i == 0) 
          {
              isPrime = false;
              break;
          }
      }
  }

  if (isPrime) 
  {
      System.out.println(num + " is a prime number.");
  } 
  else 
  {
      System.out.println(num + " is not a prime number.");
  }
	}

}
