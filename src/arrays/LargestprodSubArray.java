
/*We can solve it in O(n) by using the fact that product of a subarray of size k can be computed in O(1) time if we have product of previous subarray available with us.

curr_product = (prev_product / arr[i-1]) * arr[i + k -1]

prev_product : Product of subarray of size k beginning 
               with arr[i-1]

curr_product : Product of subarray of size k beginning 
               with arr[i]
*/


package arrays;

public class LargestprodSubArray {

	int arr[] = { 1, 5, 9, 8, 2, 4, 1, 8, 1, 2 };

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LargestprodSubArray obj = new LargestprodSubArray();

		obj.findMaxProduct();

	}

	// This function returns maximum product of a subarray
	// of size k in given arrar, arr[0..n-1]. This function
	// assumes that k is smaller than or equal to n.

	private void findMaxProduct() {
		// TODO Auto-generated method stub
		int k = 6;

		// Initialize the MaxProduct to 1, as all elements
		// in the array are positive
		int maxProd = 1;

		for (int i = 0; i < k; i++) {
			maxProd = maxProd * arr[i];
		}

		int prev_product = maxProd;
		// Consider every product beginning with arr[i]
		// where i varies from 1 to n-k-1
		for (int i = 1; i < arr.length - k; i++) {

			int curr_prod = (prev_product / arr[i - 1]) * arr[i + k - 1];

			maxProd = Math.max(curr_prod, maxProd);

			prev_product = curr_prod;

		}

		System.out.println(" Max product is " + maxProd);

	}

}
