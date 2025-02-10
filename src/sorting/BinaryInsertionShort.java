package sorting;

public class BinaryInsertionShort {

	public static void main(String[] args) {
		//int a[] = new int[] { 4, 1, 34, 23, 9, 7, 8, 5, 6, 1, 45, -9, 3 };

		int a[] = new int[30];
		
		for(int m=0;m<a.length;m++){
			
			a[m]=(int)(Math.random()*100);
		}
		
		int key, temp, low, high, middle, j;
		for (int i = 1; i < a.length; i++) {
			key = a[i];
			low = 0;
			high = i;
			j = i;

			while (low < high) {
				middle = (low + high) / 2;

				if (key > a[middle]) {
					low = middle + 1;
				} else {
					high = middle;
				}
			}

			while (j > low && key<a[j-1]) {

				a[j--] = a[j];

			}
			a[j] = key;

		}
		
		
		for(int k : a){
			
			System.out.print( k + " ,");
		}

	}
}

