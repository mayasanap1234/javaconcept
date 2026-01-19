package com.string;

public class StringBufferConcept {

	public static void main(String[] args) {
		StringBuffer m = new StringBuffer();
		System.out.println(m.append('a'));
		StringBuffer sb = new StringBuffer("maya");
		StringBuffer sb1 = sb.append("sanap");
		System.out.println(m);
		System.out.println(m.capacity());
		System.out.println(sb.reverse());

	}

}
