package Strings;

import java.util.HashMap;
import java.util.Map;

public class CountOccurrencesOfEachWordInString {

	public static void main(String[] args) {

		String str = "Test Java Automation Java Test Selenium";
		
		String [] words = str.split(" ");
		
		Map<String, Integer> hm = new HashMap<String, Integer>();
		
		for (String word : words) {
			if (hm.containsKey(word)) {
				hm.put(word,hm.get(word)+1);
			}
			else {
				hm.put(word,1);
			}		
		}
		for ( Map.Entry<String,Integer> Entry  : hm.entrySet()) {
			System.out.println(Entry.getKey()+ " = " + Entry.getValue()+"nos");
		}
		System.out.println(hm.entrySet());
	}

}
