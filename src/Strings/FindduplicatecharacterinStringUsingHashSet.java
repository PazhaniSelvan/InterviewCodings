package Strings;

import java.util.HashSet;
import java.util.Set;

public class FindduplicatecharacterinStringUsingHashSet {

	public static void main(String[] args) {

		String str = "aabbbcddghikk"; //abdk
		
		char[] CA =str.toCharArray();
		
		Set<Character> hs = new HashSet<Character>();
		Set<Character> duplicates = new HashSet<Character>();
		
//		for ( char Char  : CA) {
//			 hs.add(Char); // will consider the duplicate and save only once
//		}
//		
		for ( char Char : CA ) {
			if (hs.contains(Char)==false) {
				hs.add(Char);
			}
			else {
				duplicates.add(Char);
			}
			
		}
		System.out.println(hs.toString());
		System.out.println("Duplicates : "+duplicates.toString());
		
		
	}

}
