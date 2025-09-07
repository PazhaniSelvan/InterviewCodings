package ArrayIntegers;

public class FindSumAndAverageofArray {

	public static void main(String[] args) {

		int arr[] = {10,20,30,40,50,55};
		
		int sum = 0;
		
		for(int num : arr) {
			sum = sum + num;
		}
		
		double average = (double) sum/arr.length; // type casting , as we're converting a int into double
		int average1 =  sum/arr.length;
		System.out.println(sum);
		System.out.println(average);
		System.out.println(average1);
	}

}
