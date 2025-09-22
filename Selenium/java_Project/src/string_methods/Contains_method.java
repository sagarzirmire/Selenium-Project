package string_methods;

public class Contains_method {

	public static void main(String[] args) {
		/*
		 * Contains()--- it check perticular string is part of main string or not return
		 * type is :- Boolean 
		 * it is Case Sensitive
		 * Spaces not allowed.
		 */
		
		String s= "welcome";
		System.out.println(s.contains("wel"));//true
		
		System.out.println(s.contains("wlcm")); //false
		
	}

}
