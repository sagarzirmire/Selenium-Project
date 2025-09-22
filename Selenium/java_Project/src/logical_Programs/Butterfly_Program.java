package logical_Programs;

public class Butterfly_Program {

	public static void main(String[] args) {
		
	
		        int n = 7; // number of rows and columns

		        for (int i = 1; i <= n; i++) { // rows
		            for (int j = 1; j <= n; j++) { // columns

		                // Print * when any of these 4 conditions match
		                if (i == j || i + j == n + 1 || // both diagonals
		                    (i == 3 && j % 2 == 1) ||   // row 3: odd columns
		                    (i == 4 && j % 2 == 0) ||   // row 4: even columns
		                    (i == 5 && j % 2 == 1))     // row 5: odd columns
		                {
		                    System.out.print("* ");
		                } else {
		                    System.out.print("  ");
		                }
		            }
		            System.out.println(); // move to next line
		        }
		    }
		
	}

