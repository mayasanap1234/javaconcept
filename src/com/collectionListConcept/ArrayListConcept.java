package com.collectionListConcept;

import java.util.ArrayList;

public class ArrayListConcept {
	
	public void arrayListDemo() {
		ArrayList a = new ArrayList();
		a.add(4);
		a.add(5);
		a.add(3);
		a.add("maya");
		a.add(null);
		a.add(null);
		a.add(4);
		System.out.println(a);
		System.out.println(a.size());
		System.out.println(a.contains(null));
		System.out.println(a.get(4));
	}

	public static void main(String[] args) {
		ArrayListConcept c = new ArrayListConcept();
		c.arrayListDemo();

	}

}
