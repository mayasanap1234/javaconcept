package com.programs;

import java.util.Scanner;

public class Percentage {

	public static void main(String[] args) {
		//int percentage;
		System.out.println("enter phy marks");
		Scanner sc = new Scanner(System.in);
		int physics = sc.nextInt();
		System.out.println("enter chem marks");
		int chemistry = sc.nextInt();
		System.out.println("enter bio marks");
		int bio = sc.nextInt();
		System.out.println("enter maths marks");
		int maths = sc.nextInt();
		System.out.println("enter comp marks");
		int comp = sc.nextInt();
		
		int total = (physics+chemistry+bio+maths+comp);
		System.out.println("total is"+total);
		float percentage =(total/5);
		System.out.println(percentage);

		
	}

}
