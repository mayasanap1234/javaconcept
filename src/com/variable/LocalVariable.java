package com.variable;

public class LocalVariable {
	int num;


	public void m1() {
		int x = 10;
		int y = 12;
		int add = x + y;
		System.out.println("hiiii");
		System.out.println("addition is" + add);
	}
	public LocalVariable() {
		int p=22;
		int q=22;
		int sub = p-q;
		System.out.println("substraction is"+sub);
		
	}   

	public static void main(String[] args) {
		LocalVariable l = new LocalVariable();
		l.m1();
		
		
	}

}
