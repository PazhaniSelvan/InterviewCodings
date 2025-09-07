package ArrayIntegers;

import java.util.Arrays;

public class PrintTheArrayInReverseOrder {

	public static void main(String[] args) {

		int[] arr = {10,2,3,4,5};
		int temp;
		
		int start = 0; // 0
		int end = arr.length-1; // 5
		
		
		while (start<end) {
			temp = arr[end];
			arr[end] = arr[start]; //10 2 3
			arr[start] = temp; //5 4 3
			
			start++; //0-1-2-3
			end--; // 6-5-4-3
		}
		
		System.out.println(Arrays.toString(arr));
		
		
		//using for loop start from last 
		for (int i = arr.length-1; i>=0; i--) {
			System.out.print(arr[i] + ",");
		}
	}

}
