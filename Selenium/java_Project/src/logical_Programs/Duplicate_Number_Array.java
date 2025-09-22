package logical_Programs;

public class Duplicate_Number_Array {

	public static void main(String[] args) {
		
		int []arr= {10,60,80,90,10,50};
		
		int duplicate= arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]==duplicate) {
				
				duplicate=arr[i];
				
			}
			
		}
		System.out.println(duplicate);
	}

}
