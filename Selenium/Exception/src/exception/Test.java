package exception;

import java.util.Scanner;

public class Test {

	public void m1() throws CustomException {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter age");
		
		int age=sc.nextInt();
		

		if(age<18) {
			
			Throwable t= new Throwable("Pawan designation is SDTE");
			throw new CustomException("User Define Exception",t);
		
		}
		
	}
	public static void main(String[] args) {
		
		Test t= new Test();
		
		try {
			
		
			t.m1();
		
		}
		catch(Exception e) {
			
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
			
		}

		
	}

}
