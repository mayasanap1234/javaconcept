package com.programs;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		System.out.println("enter number to check prime or not : ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				System.out.println(num +"is not prime");
				return; 
			}
			
		}
		System.out.println(num +" is prime");
	}

}
