 package com.polymorphism;

public class MethodOverriding {

	public static void main(String[] args) {
		DerivedClass d = new DerivedClass();
		d.demo();        //derived class method
		d.display();
		BaseClass b = new DerivedClass();
		b.demo();      //base class method ..ref is of base class n object of child
		BaseClass b1 = new BaseClass();
		b1.demo();     //base class method
	}
 
}
