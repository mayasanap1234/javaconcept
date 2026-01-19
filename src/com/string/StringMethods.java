package com.string;

public class StringMethods {

	public static void main(String[] args) {
		String s = "Maya Bhagvan Sanap";
		String s1="  maya bhagvan sanap   ";
		System.out.println("length :"+s.length());
		System.out.println("uppercase :"+s.toUpperCase());
		System.out.println("lowercase :"+s.toLowerCase());
		System.out.println("Character At :"+s.charAt(3));
		System.out.println("substring is :"+s.substring(2)); //start is 2 and end is last
		System.out.println("substring is :"+s.substring(4, 12));
		System.out.println("substring is :"+s.subSequence(0, 3));
		System.out.println("index of a :"+s.indexOf('a'));
		System.out.println("last index of a :"+s.lastIndexOf('a'));
		System.out.println("equals method :"+s.equals(s1)); //compare content
		System.out.println(s==s1); //compare address
		System.out.println("equalignore case method :"+s.equalsIgnoreCase(s1));
		System.out.println("trim string :"+s1.trim());
		System.out.println("replace charater of string :"+s.replace('M', 'z'));
		System.out.println("word present in string :"+s.contains("Bhagvan"));
		System.out.println("-----------------------------------");
		System.out.println("covert string to array");
		
		String str="maya";
		char[] chars = str.toCharArray();
		for(char c: chars) {
			System.out.println(c);
		}
	}

}
