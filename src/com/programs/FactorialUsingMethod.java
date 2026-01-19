 package com.programs;

import java.util.Scanner;

public class FactorialUsingMethod {
	
	
	public static int fact(int n)
	{
		if(n==0)
		
			return 1;
		
		
			return n*fact(n-1);
	}

	public static void main(String[] args) {
		FactorialUsingMethod f = new FactorialUsingMethod();
		int n=4;
		System.out.println("factorial of " + n + " is "+ fact(n));
	}

}
