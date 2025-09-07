package Strings;

public class ReverseEachWordOfStringUsingSB {

	public static void main(String[] args) {
		
		String str = "java is good programing language";
		
		StringBuilder result = new StringBuilder();
		
		String[] words = str.split(" ");
		
		for(String word : words) {
			StringBuilder revWord = new  StringBuilder(word).reverse().append(" ");//si
			result.append(revWord); 
		}
		System.out.println(result);
		System.out.println(result.length());
		
		
		
		
	}

}
