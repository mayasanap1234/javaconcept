//single inheritance
package com.inheritance;

public class Child extends Parent{
	int m=10;
	 public void add() {
		System.out.println("child method");
	}
	 
	
	 public static void main(String[] args) {
			Child c = new Child();
			c.add(4,4);
			
			
			
		}
}
