package Strings;

import java.util.Arrays;

public class CheckGivenStringIsAnagram {

	public static void main(String[] args) {
		String str1 = "silent";
		String str2 = "jhgfds";
		
		char [] CA1 = str1.toCharArray();
		char [] CA2 = str2.toCharArray();
		
		Arrays.sort(CA1);
		Arrays.sort(CA2);
		
		if (Arrays.equals(CA1, CA2)) {
			System.out.println("given strings are Anagram");
		}
		else {
			System.out.println("given strings aren't Anagram");
		}
	}

}
