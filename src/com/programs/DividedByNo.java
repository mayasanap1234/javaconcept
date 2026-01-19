package com.programs;

import java.util.Scanner;

public class DividedByNo {

	public static void main(String[] args) {
		System.out.println("enter number to check divisible by 5and 11");
		Scanner sc = new Scanner(System.in);
		int num= sc.nextInt();
		//int num=33;
		
		if((num%5==0) && (num%11==0))
			System.out.println("divisible by 5 and 11");
		else if(num%5==0)
			System.out.println(" divisible by 5 ");
		else if(num%11==0)
			System.out.println("divisible by 11");
		else
			System.out.println("not divisible by 11 and 5");
	}

}
