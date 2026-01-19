package com.operator;

public class HomeworkOperator {

	public static void main(String[] args) {
		int i=7;
		int j =8;
		int a=7;
		int b=8;
		int r;
		//System.out.println(i++  +  j++ - i++ - --j); //7+8-8-8=-1
		//System.out.println( --j - i++ - ++j + --i - j--); //7-7-8+7-8=-9
		//System.out.println( i +  ++j +  j -  --i  +  j++  -  j); //7+9+9-6+9-10=18
		//System.out.println( a++ + ++b + --a + ++a); //7+9+7+8=31
		System.out.println(a-- - --b + b-- +  a++  -  ++a); //7-7+7+6-8=5
		//System.out.println(j++ + ++i * j + j++); //8+8*9+9 =89
	}

} 
