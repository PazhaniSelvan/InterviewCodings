package Strings;

public class PrintEvenandOddIndexCharacter {
	
	public static void main(String[] args) {
		
			String str = "javaautomation";
			System.out.print("Even index char : ");

		for (int i =0 ; i<str.length();i++) {
			if(i%2 == 0) {
				System.out.print(str.charAt(i)+" ");
			}
		}
		System.out.println(" ");

			System.out.print("Odd index char : ");
			for (int j =0 ; j<str.length();j++){
				if(j%2!=0) {
				System.out.print(str.charAt(j)+" ");
				}
			}
		}
		
	}
