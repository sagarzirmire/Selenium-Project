package practice;

public class NumberFormat {

	public void m1() {
		
		String name= "abcd";
		
		int a= Integer.parseInt(name);
		
		System.out.println(a);
	}
	public static void main(String[] args) {
		
		System.out.println("main start");
		NumberFormat n= new NumberFormat();
		
		n.m1();
		
		System.out.println("main end");
		
	}
}

