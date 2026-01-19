package com.patternprog;

public class NumericTriangle {

	public static void main(String[] args) {
		int no=1;
		for(int line=1;line<5;line++)
		{
			for (int space = 5; space > line; space--) {
				System.out.print(" ");
			}

			for (int ast = 1; ast <= line; ast++) {
				System.out.print(" "+no++);
			}

			System.out.println();
		}
	}

}
