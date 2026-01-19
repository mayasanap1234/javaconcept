package exceptionhandling;

public class FinallyNotExecute {

	public static void main(String[] args) {
		String s = "maya";
		try {
			System.exit(0);
			System.out.println(s.charAt(4));
		}
		catch (ArrayIndexOutOfBoundsException a) {
			System.out.println("string out of bound exception");
		}
		finally {
			System.out.println("we dont want to execute finally then write system.exit(0)");
		}
	}

}
