package string_methods;

public class EqualIgnoreCase_method {

	public static void main(String[] args) {
		
		/*
		 * EqualIgnoreCase()----it used to compare two string 
		 * it is not case sensetive
		 * treat lower and upper character same
		 */

		String s="welcome";
		String s1="WELCOME";
		
		System.out.println(s.equalsIgnoreCase(s1));
	}

}
