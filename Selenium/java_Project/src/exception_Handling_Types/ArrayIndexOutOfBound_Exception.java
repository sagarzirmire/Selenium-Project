package exception_Handling_Types;

public class ArrayIndexOutOfBound_Exception {

	public static void main(String[] args) {
		
		System.out.println("main start");
		
		int [] arr= {10,20,30,40,50};
		
		//System.out.println(arr.length); // get the array length
		
		System.out.println(arr[5]); // here we try to get directly the 5th index array which is not present
		
		System.out.println("main end");

	}

}
