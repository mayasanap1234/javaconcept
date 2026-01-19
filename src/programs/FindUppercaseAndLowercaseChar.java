package programs;

public class FindUppercaseAndLowercaseChar {
	public static void lowerandupper() {
		String str = "Maya Bhagvan Sanap";
		
		int uppercase=0;
		int lowercase =0;
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			/*
			 * if(Character.isUpperCase(ch)) { uppercase++; }else { lowercase++; }
			 */
		
		
		if(ch>=65 && ch<=90) {
			uppercase++;
		}else {
			lowercase++;
		}
		
	}
		System.out.println(uppercase);
		System.out.println(lowercase);
	}
	public static void main(String[] args) {
		lowerandupper();
	}

}
