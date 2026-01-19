package method;

public class recursiveMethod {

	public static void printHello(int count)
	{
		if(count<=0)
		{
			return;
		}
		System.out.println("Helloo..");
		printHello(count - 1);

	}
	public static void main(String[] args) {
		printHello(10);
		
	}

}
 