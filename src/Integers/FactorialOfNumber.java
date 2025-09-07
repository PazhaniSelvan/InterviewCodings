package Integers;

public class FactorialOfNumber {

	public static void main(String[] args) {

		
		 //factorial of number = 5! = 1*2*3*4*5 = 120
	    int n = 5;
	    //loop
	    int factorial1 = 1;
	    for (int i = 1; i<=n; i++){
	        factorial1 = factorial1 * i; //1*2*3*4*5
	    }
	    System.out.println("Using loop " + factorial1);
	    
	    //Using recursive
	        int factorial2 = RecurssiveMethod(n);
	        System.out.println("Using recurssive " + factorial2);

	    }
	    
	    //use recurssive
	    public static int RecurssiveMethod(int n){      
	        if (n==0 || n==1) return 1;  // base check , so till n-1=1 this code will call this method with (n-1) values
	        return n*RecurssiveMethod(n-1);  // this step just return the calculated value, thats it , at least the values n! , so n!
	     //   n * RecurssiveMethod(n - 1) → means "multiply the current n with the result of the recursive call".
	        //5*4=20
	        //20*3=60
	        //60*2=120
	        //120*1=120
	}

}
