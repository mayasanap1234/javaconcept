package com.programs;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		System.out.println("enter string to reverse :");
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		//String s = "maya";
		String revstring="";
		
		for(int i=s.length()-1;i>=0;i--) {
			revstring = revstring + s.charAt(i);
		}
				System.out.println("Reverse String is " +revstring );
			
	}

}
