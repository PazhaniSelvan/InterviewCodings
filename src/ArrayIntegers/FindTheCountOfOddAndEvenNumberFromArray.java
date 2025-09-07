package ArrayIntegers;

public class FindTheCountOfOddAndEvenNumberFromArray {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7,8,9};
		
		int odd = 0;
		int even = 0;
		
		int odd1 = 0;
		int even1 = 0;
		
		for (int num : arr) {
			if(num%2 == 0) {
				even++;
			}
			else {
				odd++;
			}
		}
		
		for (int i =0; i<arr.length; i++) {
			if(arr[i]%2 == 0) {
				even1++;	
			}
			else {
				odd1++;
			}
		}
		
		System.out.println("odd count:"+odd);
		System.out.println("even count:"+ even);

		System.out.println("odd count:"+odd1);
		System.out.println("even count:"+ even1);
		
	}

}
