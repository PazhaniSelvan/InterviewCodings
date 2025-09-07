package ArrayIntegers;

import java.util.HashSet;

public class FindCommonElementsBetweenTwoArrays {

	public static void main(String[] args) {

		int[] arr1 = { 1, 2, 3, 4, 5, 6, 7, 8, 9,1,2 };
		int[] arr2 = { 2, 4, 6, 8, 10, 12 };

		
		//why hashset : bcz it will remove the duplicate  from array
		HashSet<Integer> set1 = new HashSet<Integer>();

		for (int number : arr1) {
			set1.add(number);
		}

		System.out.println(set1);

		HashSet<Integer> set2 = new HashSet<Integer>();

		for (int number1 : arr2) {
			if (set1.contains(number1)) {
				set2.add(number1);
			}
		}

		System.out.println("Common or unique values : " + set2);
		
		
		//using in built HashSet Methods
		
		
		HashSet<Integer> set3 = new HashSet<Integer>();
		for (int number3 : arr2 ) {
			set3.add(number3);
		}
		System.out.println(set3);
		
		//addAll
//		set1.addAll(set3);
//		System.out.println("addAll : "+set1); //addAll : [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12]
		
		//retainsAll
		set1.retainAll(set3);
		System.out.println("retainsAll : "+set1); //retainsAll : [2, 4, 6, 8]
		
		//removeAll
//		set1.removeAll(set3);
//		System.out.println("removeAll : "+set1); //removeAll : [1, 3, 5, 7, 9]

	}

}
