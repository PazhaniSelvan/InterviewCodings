package Strings;

public class SwapTwoStrigsWithoutthirdVar {

	
	public static void main(String[] args) {

		String a = "Selenium";
		String b = "World";
		
		System.out.println("Before Swap :");
		System.out.println( "a :"+ a);
		System.out.println( "b :"+ b);

		a= a+b; //SeleniumWorld // Append a and b
		
		b = a.substring(0, a.length()-b.length());	 // 12-5=8 (0,7) -> from S to M 
		a = a.substring(b.length());  // (7) -> from "W'
		
		System.out.println("After Swap :");
		System.out.println( "a :"+ a);
		System.out.println( "b :"+ b);
	}

}
