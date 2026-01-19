package programs;

public class PalindromeString {
	
	public static void palinstring() {
		String s = "madam";
		String revstr = "";
		for(int i=s.length()-1;i>=0;i--) {
			revstr = revstr+s.charAt(i);
		}
		System.out.println(revstr);
		if(s.equals(revstr)) {
			System.out.println("string is palindrome");
		}else {
			System.out.println("string is not palindrome");
		}
	}

	public static void main(String[] args) {
		palinstring();
	}

}
