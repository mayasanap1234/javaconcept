package com.string;

public class Equaldifference {
	
	public static void equal() {
		String s = "maya";
		String s1 = "maya";
		String s3 = new String("maya");
		
		System.out.println(s==s1);
		System.out.println(s==s3);
		System.out.println(s.equals(s3));
	}

	public static void main(String[] args) {
		equal();
	}

}
