//only for understanding
package com.abstraction;
 
public abstract class AbstractClass {   //abstract class
	
	
	public  static void m1() {      //concrete method
		System.out.println("in concrete method");  //child ke obj se call hota hai
	}
	
	   abstract void m2();  //abstract method
	
	 
	 AbstractClass() {   //constructor
		System.out.println("in constructor");
		
	}
		
	

	

}
