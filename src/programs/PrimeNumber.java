package programs;

public class PrimeNumber {
	
	public static void primeno() {
		int num =0;
		boolean isPrime =true;
		
		if(num<=1) {
			isPrime=false;
		}else {
			for(int i=2;i<=num/2;i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
			}
		}
		if(isPrime) {
			System.out.println("num is prime");
		}else {
			System.out.println("not prime");
		}
		
	}

	public static void main(String[] args) {
		primeno();
	}

}
