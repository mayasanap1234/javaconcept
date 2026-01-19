package com.programs;

public class LeapYear {

	public static void main(String[] args) {

		int year =1999;
		
		if(year%4==0&& year%100!=0||year%400==0) {
			System.out.println("leap year");
		}else {
		System.out.println("non leap year");
		}

	}
}
