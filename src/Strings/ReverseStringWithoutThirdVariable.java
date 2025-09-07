package Strings;

public class ReverseStringWithoutThirdVariable {

	public static void main(String[] args) {
		
		//Using StringBuilder
		 
	    String str = "selenium";
	    		
	    System.out.println("Actual : "+ str);  
	    StringBuilder rev = new StringBuilder(str).reverse();
	    String rev1 = new StringBuilder(str).reverse().toString();
	    
	    StringBuilder SB = new StringBuilder(str);
	    System.out.println(SB.reverse());
	    System.out.println("Reversed without convertion to string: " + rev);
	    System.out.println("Reversed : " + rev1);
	    
	    
	}

}
