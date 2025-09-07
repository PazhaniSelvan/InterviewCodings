package Integers;

public class FibbanocciSeries {

	public static void main(String[] args) {

		
		 int n = 10; // Number of Fibonacci numbers to print
		 int a = 0, b = 1;
		 //System.out.print(b + " ");
		 for (int i = 2; i < n; i++) {
		 int c = a + b; // sum of the previous two numbers
		 System.out.print(c + " ");
		 a = b;
		 b = c; 
		 }
		 }
	}
