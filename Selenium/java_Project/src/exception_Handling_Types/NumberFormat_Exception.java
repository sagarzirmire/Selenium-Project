package exception_Handling_Types;

public class NumberFormat_Exception {

	public static void main(String[] args) {
		
		
	System.out.println("main start");
	
	String a="abcd"; // here we use character in string 
					// parseint is used to convert string into int
					// by cannot convert bunch of char into int using parseint metod
	
	int b= Integer.parseInt(a);//parseint is method of integer class
	
	int c= 20+b;
	System.out.println(c);
	
	System.out.println("main end");
	
	
	/*
	String a="20"; // here we use int type date in string
 	 
 	 int b= Integer.parseInt(a);
 	 
 	 int c= 30+b;
 	 
 	 System.out.println(c);

*/
	}

}
