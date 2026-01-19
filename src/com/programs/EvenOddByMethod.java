package com.programs;

import java.util.Scanner;

public class EvenOddByMethod {
	
	public void evenodd(int n) {
		
		
			if(n%2==0)
				System.out.println("numberis even");
			else
				System.out.println("number is odd");
	}
	public static void main(String[] args) {
		System.out.println("enter numberto check even odd");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		EvenOddByMethod a = new EvenOddByMethod();
		a.evenodd(n);
	}

}
