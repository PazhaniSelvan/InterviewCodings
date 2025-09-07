package ArrayIntegers;

import java.util.Scanner;

public class FindIndexOfParticularElementInArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 4, 3, 6, 5, 10, 7, 9 };
		//Scanner sc = new Scanner(System.in);
		//int n = sc.nextInt();
		int n = 9;
		boolean present = false;
		
		for (int i = 0; i < arr.length; i++) {
			if (n == arr[i]) {
				System.out.println("index of " + n + " is : " + i);
				present = true;
				break;
				
			} 
		}
		
		System.out.println(arr[3]);
		
		if(present==false) {
		System.out.println(" Given number is not present in array ");
		}	
	}

}
