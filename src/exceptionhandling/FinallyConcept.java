package exceptionhandling;

public class FinallyConcept {

	public static void main(String[] args) {
		int [] x = {1,2,3,4};
		try {
			System.out.println(x[5]);

		}
		catch (ArrayIndexOutOfBoundsException a) {
			System.out.println("ArrayOutOfBound");
		}
		
		finally {
			System.out.println("execute any how to cleanup code");
		}
	}

}
