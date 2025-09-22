package string_methods;

public class Trim_method {

	public static void main(String[] args) {
		
		/*trim()---- it is used to remove spaces from both left side and right side
					 
		*/
			
		String s= "   welcome   "; // 3 space in left side and 3 spaces in right 

		System.out.println(s); // string along with spaces
		
		System.out.println(s.trim()); // string without spaces
		
		
		
		String s1= "   welcome   ";
		
		System.out.println("Before trimming :-"+ s1.length()); // with space lenght of string
		System.out.println("After trimming :-"+s1.trim().length());
		
	}

}
