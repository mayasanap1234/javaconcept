package com.programs;

import java.util.Scanner;

public class Addition {

	
	public static void main(String[] args) {
		System.out.println("enter two number for addtion");
		
		Scanner sc = new Scanner(System.in);
		int num1= sc.nextInt();
		//System.out.println("enter second number number");

		int num2 = sc.nextInt();
		int num3 = sc.nextInt();
		int sum = num1+num2+num3;
		System.out.println("Addition is = " + sum);
		
		Demo d1= new Demo();
		d1.m1();
	}

}
