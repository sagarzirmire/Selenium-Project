package returntype;

public final class Demo {
	public void m1() {
		System.out.println("hi");
	}
	  class Test{
		public void m1() {
			System.out.println("static");
		}
	}
	  public static void main(String[] args) {
		Demo d=new Demo();
		  Demo.Test d3= d .new Test();
	}
	  public void setA(int i) {
		// TODO Auto-generated method stub
		
	  }
	  public char[] getA() {
		// TODO Auto-generated method stub
		return null;
	  }
}
