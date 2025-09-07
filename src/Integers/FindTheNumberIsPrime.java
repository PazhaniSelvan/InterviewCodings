package Integers;

public class FindTheNumberIsPrime {

	public static void main(String[] args) {
		int num = 17;
		boolean isPrime = true;
		
		//number should be greater than 1
		// should be div only by that number
		if(num<=1) {
			isPrime = false;
		}else {
			for (int i = 2;i<=Math.sqrt(num);i++) { //i<=num/2;
				if(num%i==0) {
					isPrime = false;
				}
			}
		}
		System.out.print(isPrime);
	}
}
