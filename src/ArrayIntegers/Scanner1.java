package ArrayIntegers;

import java.util.Arrays;
import java.util.Scanner;
public class Scanner1 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// Input array size
		System.out.print("Enter the number of elements in the array: ");
		int size = scanner.nextInt();

		int[] array = new int[size];
		int sum = 0;

		// Input array elements and calculate sum
		System.out.println("Enter the elements of the array:");
		for (int i = 0; i < size; i++) {
			array[i] = scanner.nextInt();
			sum += array[i];
		}

		// Calculate average
		double average = (double) sum / size;

		// Output result
		System.out.println("Sum of array elements: " + sum);
		System.out.println("Average of array elements: " + average);
		String str = (Arrays.toString(array));
		System.out.println(str);


		scanner.close();
	}
}
