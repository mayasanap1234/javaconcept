package com.interfaceconcept;

public interface InterfaceParent {
	static int j=33;
	final int k =11;   //by default in interface all variable are static finaland public
	public int h=9;
	
	public void add();
	public void display();


	default void body() {
		System.out.println("from 1.8 use default method");
	}
	
	static void staticbody() {    
		System.out.println("from 1.8 use static to inhance feature");
	}
}
