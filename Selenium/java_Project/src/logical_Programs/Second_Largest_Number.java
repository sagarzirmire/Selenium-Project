package logical_Programs;
public class Second_Largest_Number {

	public static void main(String[] args) {
		
		int[] arr = {10, 40, 50, 20, 90, 30};
		
		int largestno = arr[0];
		int secondlargestno = 0;  // Use smallest possible value
		
		for(int i = 1; i < arr.length; i++) {
			
			if(arr[i] > largestno) {
				secondlargestno = largestno;
				largestno = arr[i];
			}
			
			if(arr[i] < largestno && arr[i] > secondlargestno) {
				secondlargestno = arr[i];
			}
		}
		
		System.out.println("Second Largest Number: " + secondlargestno);
	}
}
