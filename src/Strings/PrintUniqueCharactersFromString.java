package Strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class PrintUniqueCharactersFromString {

	public static void main(String[] args) {
		String str = "programming Java Python";
		
		StringBuilder sb = new StringBuilder();
		char[] CA = str.replaceAll("\\s","").toLowerCase().toCharArray();
		//char[] CA = str.split(" ");//.toLowerCase().toCharArray(); this gives String [] 
		 
		Map<Character,Integer> hm = new HashMap<Character,Integer>();
		
		for (char C : CA) {
			if(hm.containsKey(C)) {
				hm.put(C, hm.get(C)+1);
			}
			else {
				hm.put(C, 1);
			}
		}
		
		Set<Character> cs = hm.keySet();
		//Map.Entry <Character,Integer>  entry = (Entry) hm.entrySet();
		System.out.print("These are the Unique char :");
		for( char key : cs) {
			if ( hm.get(key) == 1) {
				System.out.print(key +"="+ hm.get(key)+"  "); //h=1  i=1  j=1  t=1  v=1  y=1 
				sb.append(key).append(",");
			}
		}
		System.out.println();
		System.out.println(sb);
		
		//System.out.println(cs);
		
		
		
		
		
	}

}
