package logical_Programs;

public class Hollow_Star_Pattern_Triangle {

	public static void main(String[] args) {
		
		
		for(int row=0;row<=4;row++)//---------row
		
		{
			
			for(int col=0;col<=8;col++) //---column
			{
				
				
				if(row+col==4 || col-row==4 || row==4 && col%2==0) {
					
					
					System.out.print("*");
				}
				
				else {
					
					System.out.print(" ");
				}
			}
			
			System.out.println(" ");
		}
		
	}

}
