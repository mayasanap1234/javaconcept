package com.programs;

public class TableNumberUsingRecursive {

	public static void tableByRecursion(int num,int i)
	{
		if(i>10)
		{
			System.exit(0);
		}
		System.out.println(num*i);
		tableByRecursion(num,i+1);
	}
	public static void main(String[] args) {
		int N=8;
		tableByRecursion(N, 1);
	}

}
