package exception_Handling_Types;



public class Arithematic_Exception {

	public int m1() {
	
	System.out.println("main start");	
	
	try {
		
		System.out.println("try block start");
		int a=10/2; // result goes to infinite state because of 0
		System.out.println("try block end");
		return 10;
	}
	
	finally {
		
		System.out.println("finally block executed");
		//return 30;
	}

	}
	public static void main(String[] args) {
		
		Arithematic_Exception a= new Arithematic_Exception ();
		
		int z=a.m1();
		
		System.out.println( "******* ");
		System.out.println(z);
		
		
		
	}

}
