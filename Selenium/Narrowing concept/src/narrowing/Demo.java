package narrowing;

public class Demo {

	public void m1(Object o) {
		System.out.println("this is a object class methode");
	}
	public void m1(String name) {
		System.out.println("String class method");
	}
	public void m1(Integer a) {
		System.out.println("wraper class method");
	}
	public void m1(int a ,double b) {
		System.out.println("int method");
	}
	public void m1(float d,int c) {
		System.out.println("double method");
	}
	public void m1(long n) {
		System.out.println("long method m1");
	}
	public static void main(String args[]) {
		Demo d=new Demo();
//		d.m1((Integer)null);
		d.m1(10);
		d.m1((Object)null);
		d.m1((String)null);
		d.m1(10f, 10);
	}
}
