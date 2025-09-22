package inheritance;

public class Child extends Parent{
	
	public Child()	{
		
	// by default super() keyword present in child class if both class have non para construcotr
		System.out.println("child class constructor");
	}

	public static void main(String[] args) {
	
		Parent c = new Child();
	}
}
