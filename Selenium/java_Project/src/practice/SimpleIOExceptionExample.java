package practice;

	import java.io.FileReader;
	import java.io.IOException;

	public class SimpleIOExceptionExample {
		
	    public static void main(String[] args) {
	    	
	        try {
	            FileReader fr = new FileReader("myfile.txt"); // This file doesn't exist
	            fr.read(); // Try reading a character
	            fr.close();
	        } 
	        
	        catch (IOException e) {
	            System.out.println("An I/O error occurred: " + e.getMessage());
	        }
	        
	    }
	}


