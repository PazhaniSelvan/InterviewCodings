package Strings;

public class RemoveTheSpaceFromTheGivenString {

	public static void main(String[] args) {
		String str = "Test Java Automation Java Test Selenium";
		
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i<str.length(); i++) {
			if(str.charAt(i) != ' ') {
				sb.append(str.charAt(i));
				
				//StringBuilder result = new StringBuilder().append(str.charAt(i));
			}
		}
		System.out.println(sb);

		System.out.println(str.replace(" ",""));
	}

}
