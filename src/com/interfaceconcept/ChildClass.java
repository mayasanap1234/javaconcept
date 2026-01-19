package com.interfaceconcept;

public class ChildClass implements InterfaceParent {

	

	@Override
	public void add() {
		System.out.println("umplemented method implemented in child");
	}

	@Override
	public void display() {
		System.out.println("umplemented method implemented in child");
		
	}
	public static void main(String[] args) {
		ChildClass c = new ChildClass();
		c.add();
		c.display();
		c.body();
		InterfaceParent.staticbody();
	
		
	}
}
