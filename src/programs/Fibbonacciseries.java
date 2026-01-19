package programs;

public class Fibbonacciseries {
	
	public static void fibbonacci() {
		
	
	
	int num =7;
	int a=0;
	int b =1;
	System.out.print(a + " "+ b + " ");
	
	for(int i = 2;i<num;i++) {
		int c = a+b;
		System.out.print(c+" ");
		a=b;
		b=c;
	}
	
	}
	public static void main(String[] args) {
		fibbonacci();
	}

}
