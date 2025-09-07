package Integers;

public class FindOddOrEvenNumber {

	public static void main(String[] args) {

		//if the reminder of the number is == 0 when divide by 2, then its even
		//otherwise its a odd
		
		int num = 16;
		
		boolean res = num % 2 == 0;
		
		if (res == true) {
			System.out.println("given number is even");
		}
		else {
			System.out.println("given number is odd");
		}
	}

}
