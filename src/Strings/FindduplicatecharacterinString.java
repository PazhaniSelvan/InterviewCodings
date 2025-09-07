package Strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindduplicatecharacterinString {

	public static void main(String[] args) {
		String str1 = "Test Java Automation Java Test Selenium";
		StringBuilder SB = new StringBuilder();
		char[] CA = str1.replace(" ", "").toLowerCase().toCharArray();

		Map<Character, Integer> hp = new HashMap<Character, Integer>();

		for (char ch : CA) {
			if (hp.containsKey(ch)) {
				hp.put(ch, hp.get(ch) + 1);
			} else {
				hp.put(ch, 1);
			}
		}

		// for(Map.Entry<Character,Integer> entry : hp.entrySet()){
		// System.out.println(entry.getKey()+"="+entry.getValue());
		// }

		System.out.println("Duplicates : ");
		Set<Character> val = hp.keySet();

		for (char ch1 : val) {
			if (hp.get(ch1) > 1) {
				System.out.println(ch1 + "=" + hp.get(ch1));
				SB.append(ch1).append(" ");
			}
		}
		System.out.println("Duplicateds value are : "+SB);
		
		
		
		
	}

}
