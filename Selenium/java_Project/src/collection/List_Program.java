package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class List_Program {

	public static void main(String[] args) {

		// add 50 numbers in list and print in reverse order

		// to add

		List<Integer> l = new ArrayList<Integer>();

		   // Add numbers 0 to 50
		
		for (int i = 0; i <= 50; i++) {

			l.add(i);

		}

		// reverse the number using for loop

		/*
		 * for(int i=l.size()-1;i>=0;i--) { System.out.println(l.get(i)); }
		 * 
		 */
		
		Collections.reverse(l);
		
		 // Now use for-each to print in reverse
		
        for (Integer s : l) {
            System.out.println(s + " ");
        }
	}
}
