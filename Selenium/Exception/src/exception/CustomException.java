package exception;

public class CustomException extends Exception{

	
	public CustomException(String name,Throwable cause) {
		
		super(name,cause);
	}
}
