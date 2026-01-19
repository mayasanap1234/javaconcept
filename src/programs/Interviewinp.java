package programs;

public class Interviewinp {
	
	public static void add() {
		int num = 52384;
		int first = num/10000;
		int second = (num/100)%10;
		System.out.println(first);
		System.out.println(second);
		
		int result = first+second;
		System.out.println("Addition is "+ result);
	}

	public static void main(String[] args) {
		add();

	}

}
