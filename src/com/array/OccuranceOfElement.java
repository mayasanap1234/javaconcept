package com.array;

import java.util.Scanner;

public class OccuranceOfElement {

	public static void main(String[] args) {
		int [] arr = {1,2,1,3,1,3};
		System.out.println("enter elment to check occurance : ");
		Scanner sc = new Scanner(System.in);
		int elementToFind = sc.nextInt();
		int count = 0; 
		
		
		for(int number: arr) {
			if(number==elementToFind)
			{
				count++;
			}
		}
		System.out.println("ocuurance of " + elementToFind +" is " + count);
		
		}

}
