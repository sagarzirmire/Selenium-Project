package abstractionScenarios;

public interface I1 {
	
	//by default variables in interface are public static final
	// we initialization of varible is compulsory bcz variables are final
	// we don't create object of interface that's we declare method as static
	
	
	public static final int a=10;
	
	int b=20;
	
	// by default method of interface are public abstract
	// if any method is abstarct then class become abstract automatically
	
	 abstract void m1() ;
		
	 //after java 8 we can use static and default method in interface but it's only for this interface
	 // we cannot call or use this static and default method outside class
     /*static void m2() {
		
	}
     
     default void m10() {
    	 
     }*/
	 
	 public abstract void m3(int x);
	
	
}
