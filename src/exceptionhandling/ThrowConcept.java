package exceptionhandling;

public class ThrowConcept {
	public void demo() {
		throw new ArrayIndexOutOfBoundsException();
	}

	public static void main(String[] args) {
		new ThrowConcept().demo();
		
	}

}
