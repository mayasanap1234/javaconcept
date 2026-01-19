package com.array;

public class DuplicateEleFromArray {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,2,2};
		for(int i=0;i<arr.length;i++) {
			int a = arr[i];
			int count=0;
			if(a==-1)
				continue;
			
			for(int j =0;j<arr.length;j++) {
				if(arr[j]==a) {
					count++;
					arr[j]=-1;
				}
			}
			System.out.println("occurance of " + a + " is "+ count);
		}
		
	}

}
