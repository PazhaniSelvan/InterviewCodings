package CollectionsPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class RemoveDuplicateElementsFromAnArrayList {

	public static void main(String[] args) {

		//if you just convert a AL into a LinkedList , duplicates will be removed
		
		List<String> al =new ArrayList<String>(Arrays.asList("Ka","Rt","Hi","Ck","Rt","Hi"));
		System.out.println(al);
		
		Set <String> ll = new HashSet<String>(al);
		System.out.println(ll);
		
		List<String> ul = new ArrayList<>(ll);
		System.out.println(ul);
		
		
		//Integers 
		
		List<Integer> ali =new  ArrayList<Integer>(Arrays.asList(1,2,4,6,7,2,1,8));
		System.out.println(ali);
		
		Set<Integer> hs = new HashSet<Integer>(ali);
		System.out.println(hs);
		
		 List<Integer> uali= new ArrayList<Integer>(hs);
			System.out.println(uali);
	}
	
	
}
