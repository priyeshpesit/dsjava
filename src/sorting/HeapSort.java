package sorting;

import java.util.Arrays;

public class HeapSort {

	// int arr[] = { 100, 7, 9, 76, 21, 19, 8, 43 , 56 , 34, 12 , 2 , 89 , 1};

	static int arr[] = new int[10];

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HeapSort hs = new HeapSort();

		for (int i = 0; i < 10; i++) {

			arr[i] = (int) (Math.random() * 100);
		}

		long start = System.currentTimeMillis();
		hs.heapsort();



		System.out.println(" Arrays toString " + Arrays.toString(hs.arr));

	}

	private void heapsort() {
		// TODO Auto-generated method stub

		int n = arr.length;

		// Build heap (rearrange array)
		for (int i = n / 2 - 1; i >= 0; i--)
			heapify(arr, n, i);

		for (int i = n - 1; i >= 0; i--) {

			int temp = arr[0];
			arr[0] = arr[i];
			arr[i] = temp;
			heapify(arr, i, 0);
		}

	}

	private void heapify(int[] arr2, int n, int i) {
		// TODO Auto-generated method stub

		int left = 2 * i + 1;
		int right = 2 * i + 2;
		int smallest = i, temp;

		if (left < n && arr[smallest] > arr[left]) {
			smallest = left;

		}

		if (right < n && arr[smallest] > arr[right]) {
			smallest = right;
		}

		if (smallest != i) {
			temp = arr[i];
			arr[i] = arr[smallest];
			arr[smallest] = temp;
			heapify(arr, n, smallest);
		}

	}

}
