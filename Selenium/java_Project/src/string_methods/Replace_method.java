package string_methods;

public class Replace_method {

	public static void main(String[] args) {
		
		//replace()--- replace single/multiple (sequence) of character in string
		
		String s= "Welcome to selenium java selenium python selenium";
		System.out.println(s.replace('e', 'w'));
		
		System.out.println(s.replace("selenium", "playright"));

	}

}
