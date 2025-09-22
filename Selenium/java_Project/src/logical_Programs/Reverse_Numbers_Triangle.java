package logical_Programs;

public class Reverse_Numbers_Triangle {

	public static void main(String[] args) {

		int n=5;
		
		for(int row=n;row>=1;row--) // row  (check conditions
		{
			for(int col=1;col<=row;col++) // col
			
		{
				
			System.out.print(col+" ");
			}
			
			System.out.println();
			
		}
	}

}
