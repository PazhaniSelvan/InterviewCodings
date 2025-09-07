package Strings;

public class FindIfStringIsPalindrome {

	public static void main(String[] args) {
		//palindrome means it should read same backward and forward
		
		 String str = "madam";
	      String rev = "";
	      char ch;
	      StringBuilder SB = new StringBuilder(str);
	      
	      //System.out.println(rev= SB.reverse().toString());
	      
	      for (int i = 0; i < str.length(); i++){
	       ch = str.charAt(i);
	       rev = ch + rev;
	      }
	      
	      if (rev.equals(str)){
	        System.out.println("given string is palindrome");
	      }
	      else{
	       System.out.println("given string is not a palindrome"); 
	      }
	}

}
