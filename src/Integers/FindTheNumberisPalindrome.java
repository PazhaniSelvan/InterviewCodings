package Integers;

public class FindTheNumberisPalindrome {

	public static void main(String[] args) {

		// Palindrome = a number that reads the same backward as forward 121 , 454
		int num = 2344321;
		int origonalNum = num;
		int rev = 0;

		while (num > 0) {

			rev = rev * 10 + num % 10; // 135
			num = num / 10;

		}
		if (origonalNum == rev) {
			System.out.println("The given number is Palindrome :" + rev + "=" + origonalNum);
		} else {
			System.out.println("The given number is not a Palindrome :" + rev + "!=" + origonalNum);
		}

	}

}
