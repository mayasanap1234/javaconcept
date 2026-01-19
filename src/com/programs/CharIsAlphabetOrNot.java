package com.programs;

import java.util.Scanner;

public class CharIsAlphabetOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter character to check :");
		char ch = sc.next().charAt(0);
		
		if((ch>'a'&& ch<'z') || ( ch >'A'&&ch>'Z')) {
			System.out.println(ch + " is alphabet");
		}
		else
		{
			System.out.println(ch +" not alphabet");
		}
		
	}

}
