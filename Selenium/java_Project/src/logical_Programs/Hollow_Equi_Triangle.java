package logical_Programs;

public class Hollow_Equi_Triangle {

	public static void main(String[] args) {
		
		        int rows = 5; // Number of rows

		        for (int i = 1; i <= rows; i++) { // Outer loop for rows
		            for (int j = 1; j <= i; j++) { // Inner loop for columns

		                // Print * for first column, last column in row, or last row
		                if (j == 1 || j == i || i == rows) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }
		            }
		            System.out.println(); // Go to next line after each row
		        }
		    }

}
