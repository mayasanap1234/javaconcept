package exceptionhandling;

public class CustomException extends RuntimeException{
	public void ownException() {
		String s = "khade";
		
	}
	public void m1() {
		throw new CustomException();
	}

	public static void main(String[] args) {
		
		new CustomException().m1();
	}

}
 