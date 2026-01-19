package com.programs;

public class ReverseOnlyDigit {

	public static void main(String[] args) {
		String str = "maya12sanap1994";
		String result = "";
		String temp="";
		 
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			
			if(Character.isDigit(c)) {
				temp=temp+c;
			}else {
				if(!temp.isEmpty()) {
					result = result+reverseTemp(temp);
					temp="";
				}
				result=result+c;
			}
		}
		if(!temp.isEmpty()) {
			result = result+reverseTemp(temp);
		}
		
		System.out.println("original string "+str);
		System.out.println("string with reverse number"+result);
	}
	
	public static String reverseTemp(String temp) {
		char []arr = temp.toCharArray();
		int left=0;
		int right =arr.length-1;
		
		while(left<right) {
			char t= arr[left];
			arr[left]=arr[right];
			arr[right]=t;
			
			left++;
			right--;
			
		}
		return new String(arr);
}
	

}
