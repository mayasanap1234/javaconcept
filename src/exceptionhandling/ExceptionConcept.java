package exceptionhandling;

public class ExceptionConcept {
	public static void m1() {
		int []x= {1,2,3,4};
		String s= "maya";
		
		try {
			System.out.println(x[7]);
			System.out.println(s.charAt(2));
		}
		catch (ArrayIndexOutOfBoundsException a) {
			System.out.println("Array index out of bound");
		}
		catch (StringIndexOutOfBoundsException m) {
			System.out.println("String out of bound");
		}
		catch (Exception e) {
			System.out.println("exception occur");
		}
	}
  
	public static void main(String[] args) {

		m1();
	}

}
