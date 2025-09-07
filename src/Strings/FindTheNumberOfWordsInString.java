package Strings;

public class FindTheNumberOfWordsInString {

	public static void main(String[] args) {
		String str = "Test Java Automation Java Test Selenium";
		
		String[] SA = str.toLowerCase().split(" ");
		
		
		System.out.println(SA.length);
		System.out.println(str.length());
		
	}

}
