package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrayListConcept {
	
	public static void m1() {
		Collection<String> a = new ArrayList<String>(5);
		
		a.add("maya");
		a.add("sanap");
		a.add("swapnil");
		System.out.println(a);
		System.out.println("size of arraylist is :"+a.size());
		
	}

	public static void main(String[] args) {
		ArrayListConcept.m1();
		
		
	}

}
