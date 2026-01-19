package com.inheritance;

public class MultilevelInheritance extends MultilevelChildInheritance {
	static
	{
		System.out.println("in block");
	}
	MultilevelInheritance (){
		System.out.println("in constructor");
	}
	
	public static void main(String[] args) {
		MultilevelInheritance m = new MultilevelInheritance();
		m.substraction();
		m.addition();
	}
}
