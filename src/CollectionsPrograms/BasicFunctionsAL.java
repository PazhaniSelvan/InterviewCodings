package CollectionsPrograms;

import java.util.ArrayList;
import java.util.Iterator;

public class BasicFunctionsAL {

	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<>();
		//adding into array list
		al.add("tvs");
		al.add(1, "honda");
		al.addFirst("scooty");
		al.add("tvs");
		al.addLast("pulsar");
		al.add("yamaha");
		
		System.out.println(al);
		System.out.println("******************************");
		
		//remove functions
		al.remove(0);
		al.remove("scooty");
		
		System.out.println(al);
		System.out.println("******************************");
		
		al.removeFirst();
		al.removeLast();
		
		System.out.println(al);
		System.out.println("******************************");
		
		//check if teh string is present
		System.out.println(al.contains("scooty"));
		
		System.out.println("******************************");
		al.addFirst("scooty");
		System.out.println(al.contains("scooty"));
		
		
		System.out.println("***Travelling thorugh Array***");
		//for loop
		for(int i = 0; i<al.size(); i++) {
			System.out.println(al.get(i));
		}
		System.out.println("***Travelling thorugh Array***");
		//for each
		for(String S : al) {
			System.out.println(S);
		}
		
		System.out.println("***Travelling thorugh Array***");
		
		//using iterator
		Iterator<String> it = al.iterator();
		while(it.hasNext()){
			System.out.println(it.next());
		}
	}

}
