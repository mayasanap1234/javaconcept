package com.inheritance;

public class MultilevelChildInheritance extends MultilevelInheritanceParent{
	
	MultilevelChildInheritance (){
		System.out.println("in MultilevelInheritanceParent constructor");
	}
int m=11,n=1;
int ans;
	public void substraction() {
		ans=m-n;
		System.out.println(ans);
	}

}
