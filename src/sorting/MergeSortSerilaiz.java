package sorting;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;



public class MergeSortSerilaiz {

	static Integer a[] ;
	static int tempArray[];

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> ar = new ArrayList<Integer>();
		
		 try
	      {
	         FileInputStream fileIn = new FileInputStream("array.ser");
	         ObjectInputStream in = new ObjectInputStream(fileIn);
	         ar= (ArrayList<Integer>) in.readObject();
	         in.close();
	         fileIn.close();
	      }catch(IOException i)
	      {
	         i.printStackTrace();
	         return;
	      }catch(ClassNotFoundException c)
	      {
	         System.out.println("Employee class not found");
	         c.printStackTrace();
	         return;
	      }
		 
		 a= ar.toArray(new Integer[ar.size()]);
		 tempArray= new int[a.length];
		


		int beg = 0;
		int end = a.length - 1;
		
		long start = System.currentTimeMillis();

		mergeSort(beg, end);
		
	//	System.out.println(" Array a sotting" + Arrays.toString(a));
		
		long total =  System.currentTimeMillis();
		
		System.out.println( total-start);
		
		

	}



	private static void mergeSort( int beg, int end) {

		int mid = 0;

		if (beg < end) {

			mid = (beg + end) / 2;

			mergeSort(beg, mid);
			mergeSort(mid + 1, end);
			mergeSortedArray(beg, mid, mid + 1, end);
		}

		// TODO Auto-generated method stub

	}

	private static void mergeSortedArray( int beg, int mid, int mid_1,
			int end) {

         for (int i = beg; i <= end; i++) {
	            tempArray[i] = a[i];
	        }


		int i = beg;
		int j = mid_1;
		int k = beg;

		while (i <= mid && j <= end) {

			if (tempArray[i] < tempArray[j]) {

				a[k] = tempArray[i];
				i++;
			} else {

				a[k] = tempArray[j];
				j++;
			}
			k++;
		}

		while (i <= mid) {

			a[k] = tempArray[i];
			i++;
			k++;

		}
		
		while(j<=end){
			a[k]=tempArray[j];
			j++;
			k++;
		}

		// TODO Auto-generated method stub

	}

}
