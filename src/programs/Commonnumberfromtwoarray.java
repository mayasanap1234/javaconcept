package programs;

public class Commonnumberfromtwoarray {
	public static void commonnum() {
		int a [] = {1,2,3,4,5};
		int b[] = {5,4,7,8,9};
		
		for(int i=0;i<=a.length-1;i++) {
			for(int j=0;j<=b.length-1;j++) {
				if(a[i]==b[j]) {
					System.out.println(a[i]);
				}
			}
		}
	}

	public static void main(String[] args) {
		commonnum();
	}

}
