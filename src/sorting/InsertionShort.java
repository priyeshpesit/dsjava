package sorting;

public class InsertionShort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1 ,3 ,9 ,8 ,2 ,7 ,5};
		int key, j;
		int count = 0;
		for (int i = 1; i < arr.length; i++) {
			j = i;
			key = arr[i];

			while (j > 0 && key < arr[j - 1]) {
				arr[j--] = arr[j];
				count ++;
			}

			arr[j] = key;

		}
		
		System.out.println(count);
		 for(int a : arr){
			 
			 //System.out.print( a + " , ");
		 }

	}

}
