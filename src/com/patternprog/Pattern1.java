package com.patternprog;

import java.util.Scanner;

public class Pattern1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number:");
		int n =sc.nextInt();
		for(int line=1;line<=n;line++) {
			for(int j=4;j>=line;j--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
