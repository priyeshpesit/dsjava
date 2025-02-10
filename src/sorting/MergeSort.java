package sorting;

import java.util.Arrays;

public class MergeSort {

	static int a[] = new int[100];
	static int tempArray[];

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for (int i = 0; i < 100; i++) {

			a[i] = (int)(Math.random()*1000);
		}

		tempArray = new int[a.length];

		int beg = 0;
		int end = a.length - 1;

		long start = System.currentTimeMillis();

		mergeSort(beg, end);

        System.out.println(" Arrays toString " + Arrays.toString(a));

	}

	private void sort() {
		// TODO Auto-generated method stub

	}

	private static void mergeSort(int beg, int end) {

		int mid = 0;

		if (beg < end) {

			mid = (beg + end) / 2;

			mergeSort(beg, mid);
			mergeSort(mid + 1, end);
			mergeSortedArray(beg, mid, mid + 1, end);
		}

		// TODO Auto-generated method stub

	}

	private static void mergeSortedArray(int beg, int mid, int mid_1, int end) {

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

		/*
		 * while(j<=end){ a[k]=tempArray[j]; j++; k++; }
		 */

		// TODO Auto-generated method stub

	}

}
