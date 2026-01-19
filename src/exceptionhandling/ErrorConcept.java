package exceptionhandling;

public class ErrorConcept {
	public void m1() {
		m1();
	}

	public static void main(String[] args) {
		try
		{
		new ErrorConcept().m1();
		}catch (Exception e) 
		{
			System.out.println("hiii eerror not handle");
		}
	}

}
