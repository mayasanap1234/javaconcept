package com.programs;

import java.util.Scanner;

public class FactorialUsingRecursive {
	int fact=1;
	
	public  void fact(int n)
	{
//		Scanner sc = new Scanner(System.in);
//		System.out.println("enter number");

		//int n = sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		System.out.println(fact);
		//fact(n);
	}

	public static void main(String[] args) {
		FactorialUsingRecursive f = new FactorialUsingRecursive();
		f.fact(5);
	}

}
