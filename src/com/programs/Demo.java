package com.programs;

public class Demo {
	
	 int i =5;   //instance variable
	static int j = 6;     //static variable
	
	 public void m1() {
		int k = 6;    //local variable
		int sum = i+j;
		System.out.println("Addition is "+sum);
	}

	public static void main(String[] args) {
		
		Demo d = new Demo();
		d.m1();
	}

}
