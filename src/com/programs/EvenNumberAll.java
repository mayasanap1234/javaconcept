package com.programs;

import java.util.Scanner;

public class EvenNumberAll {

	public static void main(String[] args) {
		System.out.println("print even number upto");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		System.out.println("even numbers are");
		for(int i=1;i<=num;i++)
		{
			if(i%2==0) {
			System.out.println(i + "\n");
			}
		}
	}

}
