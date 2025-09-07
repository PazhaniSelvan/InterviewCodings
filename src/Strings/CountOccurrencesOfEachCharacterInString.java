package Strings;

import java.util.HashMap;
import java.util.Map;

public class CountOccurrencesOfEachCharacterInString {

	public static void main(String[] args) {
		//String str = "Test Java Automation Java Test Selenium";
		String str1 = "Test Java Automation Java Test Selenium";
	       String str = str1.replace(" ","").toLowerCase();
//	       System.out.println(str1);

		//String str1 = str.replace(" ", "").toLowerCase();
		char[] CA = str.toCharArray();

		Map<Character, Integer> hm = new HashMap<Character, Integer>();

		for (char ch : CA) {
			if (hm.containsKey(ch)) {
				hm.put(ch, hm.get(ch) + 1);
			} else {
				hm.put(ch, 1);
			}
		}
		System.out.print("Occurance of each character :");

		
		for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
			System.out.print(entry.getKey() + "=" + entry.getValue()+"  ");
		}

	}

}
