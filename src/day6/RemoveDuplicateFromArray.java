package day6;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateFromArray {
	
	public static void main(String[] args) {
		 
		int[] arr = {1,1,3,3,4,4,5,6,7,8};
		
		Set <Integer> set = new LinkedHashSet<>();
		for (int num : arr) {
			set.add(num);
			
		}
		System.out.println(set);
		
		// Swapping of two variables
		
		String x = "water";
		String y = "petrol";
		String temp;
		
		temp = x;
		x = y;
		y = temp;
		
		System.out.println("The Value of X is: " + x );
		System.out.println("The Value of Y is: " + y );
	}

}
