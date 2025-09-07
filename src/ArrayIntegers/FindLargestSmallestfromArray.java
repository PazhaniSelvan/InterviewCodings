package ArrayIntegers;

public class FindLargestSmallestfromArray {

	public static void main(String[] args) {

		// find larget and smallest from Array
		int[] array = { 12, 34, 56, 78, 21, 43, 52,79 };
						//0,1,2,3,4,5,6
		int largest = array[0];
		int smallest = array[0];

		for (int i = 1; i < array.length; i++) {
			if (largest < array[i]) {
				largest = array[i];
			}
		}

		for (int j = 1; j < array.length; j++) {
			if (smallest > array[j]) {
				smallest = array[j];
			}
		}

		System.out.println("Largest :" + largest);
		System.out.println("Smallest :" + smallest);

		// using for each

		for (int num : array) {
			if (largest < num) {
				largest = num;
			}
		}

		for (int num1 : array) {
			if (smallest > num1) {
				smallest = num1;
			}
		}

		System.out.println("Largest :" + largest);
		System.out.println("Smallest :" + smallest);

	}

}
