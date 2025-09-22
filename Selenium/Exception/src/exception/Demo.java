package exception;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Demo {

	public static void main(String[] args) {
		Set<Integer> hs=new HashSet<Integer>();
		hs.add(10);
		hs.add(30);
		hs.add(34);
		hs.add(10);
		hs.add(20);
		
	
		System.out.println(hs);
		for(int a:hs) {
			System.out.println(a);
		}
	}
}
