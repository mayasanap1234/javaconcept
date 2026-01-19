package com.abstraction;

public class AbstractChild extends AbstractClass{
	
	@Override
	public void m2() {
		System.out.println("abstract method");
	}
public static void main(String[] args) {
	AbstractChild a = new AbstractChild(); //constructor call first n then object created
	a.m1();
	a.m2();

	
}

}
