package returntype;

public class Test {
// return type with variable
	
	public Demo m1() {
		
		Demo d= new Demo();
		d.setA(100);
		
      return d;
	}
	
	public static void main(String[] args) {
		
		Test t= new Test();
		
		t.m1();
		System.out.println(t.m1());
		
		System.out.println(t.m1().getA());
		
		Demo w =t.m1();
		System.out.println(w.getA());
	}
}
