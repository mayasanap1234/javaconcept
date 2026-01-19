package com.array;

public class CommonElementFromTwoArray {

	public static void main(String[] args) {
		int [] arr = {1,2,3,4,5};
		int [] arr1 = {2,3,4,5};
		
		
		System.out.println("common elements are :");

		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr1.length;j++) {
				if(arr[i]==arr1[j]) {
					
					System.out.println(arr[i]);
				}
			}
		}
		
	}

}
