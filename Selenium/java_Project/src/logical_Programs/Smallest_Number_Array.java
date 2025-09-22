package logical_Programs;

public class Smallest_Number_Array {

	public static void main(String[] args) {
	
		int []arr= {50,40,30,5,11};
		
		int min=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]<min) {
				
				min=arr[i];
			}
		}

		System.out.println(min);
	}

}
