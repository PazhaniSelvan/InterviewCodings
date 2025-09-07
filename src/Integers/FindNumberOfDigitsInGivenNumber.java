package Integers;

public class FindNumberOfDigitsInGivenNumber {

	public static void main(String[] args) {

		int num = -123456789;
		int digits = 0;

		int temp = Math.abs(num); // this will help to handle the negative value too

		if (temp == 0) {
			digits = 1;
		} else {
			while (temp > 0) {
				temp = temp / 10; // temp /= 10;
				digits++;
			}
		}
		System.out.println("Number of digits in a given int : " + digits);
	}
}
