package matrix;

import java.util.Arrays;


/*Given an image represented by an NxN matrix, where each pixel in the image is 4
   bytes, write a method to rotate the image by 90 degrees Can you do this in place?*/

public class MatrixRotate {
	
	

	public static void main(String[] args) {
		
		int arr[][] = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 },
						{ 13, 14, 15, 16 } };
	
		   rotate(arr , arr.length);
		   
		   
		       for(int i =0 ; i <arr.length;i++){
		    	   
		    	     for(int j =0 ; j< arr[0].length;j++){
		    	    	 
		    	    	 System.out.print(arr[i][j] + "  ");
		    	    	 
		    	     }
		    	     
		    	     System.out.println();
		    	   
		       }

	}
	
	
	
	public static void rotate(int[][] matrix, int n) {
		for (int layer = 0; layer < n / 2; ++layer) {
		 int first = layer;
		 int last = n - 1 - layer;
		 for(int i = first; i < last; ++i) {
		 int offset = i - first;
		 int top = matrix[first][i]; // save top
		 // left -> top
		 matrix[first][i] = matrix[last-offset][first];
		
		 // bottom -> left
		 matrix[last-offset][first] = matrix[last][last - offset];
		
		 // right -> bottom
		 matrix[last][last - offset] = matrix[i][last];
		
		 // top -> right
		 matrix[i][last] = top; // right <- saved top
		    }
		   }
		}

}
