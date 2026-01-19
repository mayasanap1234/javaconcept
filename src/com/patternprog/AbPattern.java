package com.patternprog;

public class AbPattern {

	public static void main(String[] args) {
		
		for(int i=1;i<=4;i++)
		{
			char x='a';
			for(int j=1;j<=i;j++)
			{
				System.out.print(x);
				x++;
			}
			System.out.println();
		}
	}

}
