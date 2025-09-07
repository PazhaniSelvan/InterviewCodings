package Strings;

public class ReverseStringUsingThirdVar {

	public static void main(String[] args) {

		String str = "selenium";
		String rev = "";
		char ch;
		for ( int i = 0; i<str.length(); i++)
		{
			 ch = str.charAt(i);
			rev = ch + rev;	//muineles
		}
		System.out.println(rev);
		System.out.println(str.length());
		}	
}
