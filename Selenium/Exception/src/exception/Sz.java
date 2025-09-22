package exception;

import java.util.Scanner;

public class Sz {

	public Sz() {
		
	}
	int namelength;
	public void m1()  {
		
		String name="sagar";
		 namelength =(name.length());
		
		 
		  Scanner sc= new Scanner(System.in);
		  
		  System.out.println("Enter number");
		  namelength=sc.nextInt();
	
	    
	   try {
		 
	   
	     if(namelength<5) {
	    	 
	    	 throw new SagarsException("Sagar knows Exception Handling concept");
	     }
	   }
	     
	     catch(Exception e) {
	    	 
	    	 System.out.println(e.getMessage());
	    	 
	     }
	}
	
	public static void main(String[] args) {
		
		Sz s= new Sz();
		s.m1();

	}

}
