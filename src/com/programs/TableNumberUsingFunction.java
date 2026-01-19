package com.programs;

public class TableNumberUsingFunction {

	public static void table(int n)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(n*i);
		}
	}
	public static void main(String[] args) {
		System.out.println("Table of 6 is");
		table(6);
		System.out.println("Table of 7 is");
		table(8);
	}

}
