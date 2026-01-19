//multiple classes are allow in one file but only one class is public 
//file name and public class name will be same
//main method return in public class



package com.inheritance;

  class SingleInheritanceParent{
	
	public void m1() {
		System.out.println("hiiiii");
	}
}

 class SingleInheritanceChild extends SingleInheritanceParent{
	public void m2() {
		System.out.println("helloooo");
	}
	
}

  public class SingleInheritance {

	public static void main(String[] args) {
		SingleInheritanceChild c = new SingleInheritanceChild();
		c.m1();
		c.m2();
	
		
		
	}

}
