package matrix;

public class PrintingOuterRows {

	public static void main(String[] args) {

		int arr[][] = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 },
				{ 13, 14, 15, 16 } };

		printouter(arr);

	}

	private static void printouter(int[][] arr) {

	
		for (int i = 0; i < arr.length; i++) {
			
			for(int j=0; j<arr[i].length;j++){
				
				if(i==0 || j==0 || i==arr.length-1 || j == arr[i].length-1){
					
					System.out.println(arr[i][j]);
				}
				
			}

		

		}

	}

}
