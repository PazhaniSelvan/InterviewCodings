package Strings;

public class ReverseEachWordOfString {

	public static void main(String[] args) {
		
		String str = "java is good programing language";
		String revSentence=" ";
		String revSentence1 =" ";
		String[] words = str.split(" ");
		
		for(int i = 0; i<words.length; i++) {
			String word = words[i]; // java
			
			String revWord = "";
			char ch;
			for (int j = 0; j<word.length(); j++) {
				ch = word.charAt(j);
				revWord = ch + revWord;
			}
			revSentence = revWord+" "+revSentence; 
			revSentence1 = revSentence1 + revWord + " ";
		}
		System.out.println(revSentence);
		System.out.println(revSentence1);	
	}

}
