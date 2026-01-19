package com.inheritance;

public class MultilevelInheritanceParent {
	static {
		System.out.println("in MultilevelInheritanceParent block");
	}
	MultilevelInheritanceParent (){
		System.out.println("in MultilevelInheritanceParent constructor");
	}
	int x=10,y=6;
	int result;
	public void addition() {
		result = x+y;
		System.out.println(result);
	}

}
