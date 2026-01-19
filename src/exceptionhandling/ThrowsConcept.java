package exceptionhandling;

public class ThrowsConcept {
	public static void m1() throws ArrayIndexOutOfBoundsException,StringIndexOutOfBoundsException  {
		String s = "sanap";
		System.out.println(s.charAt(6));
		int [] m = {3,4,5};
		System.out.println(m[5]);
		
	}
	public static void m2() {
		int [] x = {1,2,3,4};
		try {
			System.out.println(x[5]);
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array out of bound exception" );
		}
	}

	public static void main(String[] args) {
		ThrowsConcept.m1();
		ThrowsConcept.m2();
	}

}
