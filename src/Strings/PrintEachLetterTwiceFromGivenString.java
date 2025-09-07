package Strings;

public class PrintEachLetterTwiceFromGivenString {

	public static void main(String[] args) {

		String str = "java";

		System.out.print("using SB : ");

		StringBuilder SB = new StringBuilder();
		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);
			SB.append(ch).append(ch + " ");
		}

		System.out.println(SB);

		System.out.print("using for twice : ");
		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);
			System.out.print(ch);
			System.out.print(ch);
		}
	}

}
