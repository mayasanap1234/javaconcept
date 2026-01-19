//Hierarchical inheritance means one parent class and multiple child class
//here Hierarchicalchild1 is parent class and Hierarchicalchild1,
//Hierarchicalchild2, Hierarchicalchild3 are child of Hierarchicalchild1
//package com.inheritance;

package com.inheritance;

public class HierarchicalInheritance {

	public static void main(String[] args) {
		HierarchicalChild1 c1 = new HierarchicalChild1();
		c1.create();  //parent class method
		c1.child1();  //self method
		HierarchicalChild2 c2 = new HierarchicalChild2();
		c2.create();
		c2.child2();
		HierarchicalChild3 c3 = new HierarchicalChild3();
		c3.create();
		c3.child3();
		
	}

}
