package programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayinAscending {
	
	public static void arrayinascending() {
	Integer [] arr = {1,7,6,5,4,8,9};
	
	List<Integer> li = Arrays.asList(arr);
	Collections.sort(li);
	System.out.println(li);
	
}
	public static void arrayindescending() {
		Integer [] arr1 = {3,4,5,1,33,4,5};
		List<Integer> li1 = Arrays.asList(arr1);
		Collections.sort(li1,Collections.reverseOrder());
		System.out.println(li1);
	}
	

	public static void main(String[] args) {
		arrayinascending();
		arrayindescending();
	}

}
