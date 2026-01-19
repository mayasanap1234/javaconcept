package com.singleton;

public class Singleton {
	
	private  static Singleton object;
	
	private Singleton() {
		
	}
	public static Singleton getInstance() {
		if(object==null)
		{
			object = new Singleton();
			//System.out.println("object created");

		}
		//System.out.println("object return");
		return object;
	}
	
	public void m1() {
		System.out.println("helloooo");
	}

	public static void main(String[] args) {
		//Singleton object = new Singleton(); //constructor is private so
		
		Singleton obj = Singleton.getInstance();//object created
		Singleton obj2= Singleton.getInstance();
		obj.m1();

		
	}

}
