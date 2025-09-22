package string_methods;

public class Concat_method {

	public static void main(String[] args) {
		
		
		/*
		 * concat() --- it used to concat two String. at a time we can concat only two
		 *			 strings we can concat same string with same string
		 * 
		 *  int + int = addition
		 *  String + String= concat 
		 *  String + int = concat
		 */
		
		String s="welcome";
		String s1="to java";
		// s2="automation";
		
		System.out.println(s+s1);
		System.out.println(s.concat(s1));
		
		// how to concat 3 string 
		
		String s3="welcome";
		String s4="to java";
		String s5="automation";
		
		System.out.println(s3+s4+s5);
		
		 		//or
		
		System.out.println(s3.concat(s4+s5));
		
				//or
		System.out.println(s3.concat(s4).concat(s5));
		
				//or 
		System.out.println("welcome"+"to java"+"automation");
		
				
		
	}

}
