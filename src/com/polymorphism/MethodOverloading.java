//method overloading is same method name and different list of argument and

//seq of datatype  list of argument is also different means m1(int x) m1(int z)
//error come bcz datatype also different

//no rule for access modifier  we use any access modifier ...
//bcz all are in same class

package com.polymorphism;

public class MethodOverloading {
	
	public  void display() {     
		System.out.println("display number :");
	}
	public final  void display(int x,int y) {  //final method overloaded
		 int r = x+y;      //local variable
		System.out.println("addition is " +r);

	}
	public static void display(int m) {    //static method overloaded
		System.out.println("display number :"+ m);
	}

	public static void main(String[] args) {
		
		MethodOverloading m = new MethodOverloading();
		m.display(4);
		m.display(55, 5);
		m.display();

	}

}
