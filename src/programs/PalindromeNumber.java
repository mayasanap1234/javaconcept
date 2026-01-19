package programs;

public class PalindromeNumber {
	public static void palindromenum() {
		int num =122;
		int result=0;
		int a =num;
		while(num!=0) {
			int rem = num%10;
			 result = result*10+rem;
			 num = num/10;
		}
		System.out.println(result);
		System.out.println(a);
		
		if(a==result) {
			System.out.println("number is palindrome");
		}else {
			System.out.println("number is not palindrome");
		}
	}

	public static void main(String[] args) {
		palindromenum();
	}

}
