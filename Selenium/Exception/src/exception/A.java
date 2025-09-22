
package exception;
public class A {

	public static void main(String[] args) {
		try {
		Class.forName("z");
	}
		catch(ClassNotFoundException e) {
			System.out.println(e.getLocalizedMessage());
			e.printStackTrace();
		}
}
}