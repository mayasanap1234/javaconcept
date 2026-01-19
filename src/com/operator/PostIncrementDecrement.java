package com.operator;

public class PostIncrementDecrement {

	public static void main(String[] args) {
		int i=7;
		int j=8;
		System.out.println(i++  +  j++ - i++ - --j);
		//7+8-8-8=-1
	}

}
