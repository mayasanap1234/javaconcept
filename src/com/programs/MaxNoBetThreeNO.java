package com.programs;

import java.util.Scanner;

public class MaxNoBetThreeNO {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter first number");
		int num1= sc.nextInt();
		System.out.println("enter second number");
		int num2= sc.nextInt();
		System.out.println("enter third number");
		int num3 = sc.nextInt();
		
		if(num1>=num2 && num1>=num3)
		{
			System.out.println(num1 +"num 1 is max");
		}else if(num2>=num1 &&num2>=num3) {
			System.out.println(num2 +" is max");
		}else
		{
			System.out.println(num3 +" is max");
		}
		
		System.out.println("------------------");
		
		int max= Math.max(num1, Math.max(num2, num3));
		System.out.println(max + " is max number");
	}

}
