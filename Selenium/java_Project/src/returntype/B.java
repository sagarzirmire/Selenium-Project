package returntype;

public class B extends A {
	
	public static void m1(String name)	{
		
		System.out.println("m1 of B class");
	}

	public void m3() {
		
		System.out.println("m3 of B class");
	}
	public static void main(String[] args) {
		
//		A a= new A();
//		a.m1();
//		a.m2();
//		
//		
//		B b= new B();
//		b.m1();
//		b.m2();
//		b.m3();
//		
		A a1= new B();

		a1.m1(10);
		//a1.m2();
	}

}
