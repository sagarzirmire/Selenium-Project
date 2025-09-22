package returntype;

public class student {

	public int m1() {
		
		int a=100;
		
		return a;
	}
	
	public static void main(String [] args) {
		
		student s= new student();
		
		s.m1(); // blank space
	
		System.out.println(s.m1());
		
		
	}
}
