package logical_Programs;

public class Largest_Number_Array {

	public static void main(String[] args) {
		
		int [] arr= {45,78,65,15,12,6};
		
		int max= arr[0];
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>max) {
				
				max=arr[i];
			}
		}

		System.out.println(max);
	}

}


