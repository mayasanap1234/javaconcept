package method;

public class MethodCallByValue {
	
	 static int addition(int x ,int y)
	{
		return x+y;
		
	}
	 static int multiplication(int a,int b)
	{
		return a*b;
		 
	}
	public static void main(String[] args) {
		//MethodCallByValue m = new MethodCallByValue();             //same class no need of object
	int addresult =addition(1,12);
	int mulresult =multiplication(2, 3 );
	
	System.out.println(addresult);
	System.out.println(mulresult);

		
	}

}
