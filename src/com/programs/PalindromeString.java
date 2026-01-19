package com.programs;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		System.out.println("enter string to check");
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String  revStr="";
		
		int strlength = s.length();
		for(int i=(strlength-1) ; i>=0;i--)
		{
			revStr= revStr + s.charAt(i);
			
		}

		if(s.equals(revStr)) 
			
			System.out.println("string " + s +" is palindrome");

		else
		System.out.println("string "+ s + " not palindrome");
	}

}
