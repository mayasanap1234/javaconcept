package com.string;

public class StringConcept {

	public static void main(String[] args) {
		String s ="maya"; //string is immutable
		String s1 = new String("Swapnil");
		
		String t =s.concat(s1);   //ref t is imp 
		System.out.println(s);
		System.out.println(s1);
		System.out.println(t);
	}

}
