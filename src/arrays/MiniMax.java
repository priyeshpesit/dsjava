package arrays;

import java.util.Arrays;
import java.util.function.IntSupplier;
import java.util.stream.IntStream;


class Pair{
	
	int max;
	int min;
	@Override
	public String toString() {
		return "Pair [max=" + max + ", min=" + min + "]";
	}
	
	
}




public class MiniMax {

	public static void main(String[] args) {

		IntSupplier supp = () -> (int) (Math.random() * 100);

		int arr[] = IntStream.generate(supp).limit(10).toArray();

		System.out.println("Arrays as List " + Arrays.toString(arr));

		System.out.println(getMinMax(arr, 0, arr.length - 1));

	}

	public static Pair getMinMax(int arr[], int low, int high) {

		Pair minmax = new Pair();
		Pair mmr = new Pair();
		Pair mml = new Pair();

		int mid;

		if (low == high) {

			minmax.min = arr[low];
			minmax.max = arr[high];
			return minmax;
		}

		if (high == low + 1) {
			if (arr[low] > arr[high]) {
				minmax.max = arr[low];
				minmax.min = arr[high];
			} else {
				minmax.max = arr[high];
				minmax.min = arr[low];
			}
			return minmax;
		}

		/* If there are more than 2 elements */
		mid = (low + high) / 2;
		mml = getMinMax(arr, low, mid);
		mmr = getMinMax(arr, mid + 1, high);

		/* compare minimums of two parts */
		if (mml.min < mmr.min)
			minmax.min = mml.min;
		else
			minmax.min = mmr.min;

		/* compare maximums of two parts */
		if (mml.max > mmr.max)
			minmax.max = mml.max;
		else
			minmax.max = mmr.max;

		return minmax;
	}

}
