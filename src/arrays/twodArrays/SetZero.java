package arrays.twodArrays;

public class SetZero {

	public static void main(String[] args) {
		
		
		int matrix[][] = new int [][] { 
						            {1 , 0 ,3 , 4} ,
		                           {5 , 6, 7 , 8 } ,
		                           {9 , 10 ,0 ,12 },
		                           {13 , 14 ,15 ,16}} ;
		
		setzero(matrix);
		
		int lrow = matrix.length;
		int lcol = matrix[0].length;
		
		for (int i = 0; i < lrow; i++) {

			for (int j = 0; j < lcol; j++) {
				
				System.out.print(matrix[i][j] + " ");
				
			}
			
			System.out.println();
			
		}
		
		

	}

	private static void setzero(int[][] matrix) {

		int lrow = matrix.length;
		int lcol = matrix[0].length;

		boolean row[] = new boolean[lrow];
		boolean col[] = new boolean[lcol];

		for (int i = 0; i < lrow; i++) {

			for (int j = 0; j < lcol; j++) {

				if (matrix[i][j] == 0) {

					row[i] = true;
					col[j] = true;
				}

			}

		}
		
		  for(int i=0;i<row.length;i++){
			  
			  if(row[i]){
				  nullifyRow(matrix, i);
			  }
		  }
		  
		  for(int i=0;i<col.length;i++){
			  
			  if(col[i]){
				  nullifyCol(matrix , i);
			  }
		  }
		  

	}

	private static void nullifyCol(int[][] matrix , int col) {
		
	      for(int i=0;i<matrix.length;i++){
    	      matrix[i][col]=0;
      }
		
	}

	private static void nullifyRow(int[][] matrix, int row) {
              
		      for(int i=0;i<matrix[0].length;i++){
		    	      matrix[row][i]=0;
		      }
		 
		
	}

}
