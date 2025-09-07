 package ArrayIntegers;

import java.util.Scanner;

public class FindArrayIsSorted1 {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };
		// int[] arr = {5,4,3,2,1};
		// int[] arr = {1,2,3,6,4,5};

		boolean ascending = true;
		boolean descending = true;
		
		System.out.println(arr.length - 1);
		System.out.println(arr.length);
		
		for (int i = 0; i <arr.length - 1; i++) {
			if (arr[i] < arr[i + 1]) { // 5<4,4<3,3<2
				descending = false;
			} else if (arr[i] > arr[i + 1]) {
				ascending = false;
			}
		}

		if (ascending == true) {
			System.out.println("Given array is sorted in ascending order");
		} else if (descending == true) {
			System.out.println("Given array is sorted in descending order");
		} else {
			System.out.println("Given array is not sorted");
		}

		if (ascending) {
			System.out.println("arr is ascendig");
		} else if (descending) {
			System.out.println("arr is descending");
		} else {
			System.out.println("arr is not sorted");
		}
	}
}