package Integers;

public class FindArmstrongNumber {

	public static void main(String[] args) {

		int num = 153;
		int originalNum = num;
		double sum = 0;

		int power = Integer.toString(num).length();
		System.out.println(power);

		//for(int i =1; i<=power; i++) {
		while (num > 0) {
			int digit = num % 10;

			sum = sum + (Math.pow(digit, power));// 27+75+1
			num = num / 10;
		}

		if (originalNum == sum) {
			System.out.println("number is Armstrang");
		} else {
			System.out.println("number is Not Armstrang");
		}
	}

}
