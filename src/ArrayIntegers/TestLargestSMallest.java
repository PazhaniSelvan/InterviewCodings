package ArrayIntegers;

public class TestLargestSMallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {1,10,2,3,4,5,6,7};
	      //int arr[] = {7,6,5,4,3,2,1,10};
	      
	      int largest = arr[0];
	      int smallest = arr[0];
	      
	      for(int i = 0; i<arr.length-1; i++){//L = 7, 
	        
	        if(arr[i]<arr[i+1]){ //0<1,1<2,2<3,3<4,4<5,5<6
	          largest = arr[i+1];  
	        }
	      }
	        
	        
	        for(int j = 0; j<arr.length-1; j++){
	        
	        if(arr[j]>arr[j+1]){
	          smallest = arr[j];  
	        }
	      }
	      
	      System.out.println("Largest number is : "+ largest);
	      System.out.println("Smallest number is : "+ smallest);
	    }
	}
