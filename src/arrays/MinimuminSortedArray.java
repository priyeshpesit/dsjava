package arrays;

public class MinimuminSortedArray {
	
	

	public static void main(String[] args) {
	
		
		 int arr[] =  {5, 6, 17, 2, 3, 4};
		 
		System.out.println(getmin(arr , 0 , arr.length-1));

	}

	private static int getmin(int[] arr , int low , int high) {
		
		if(high<low){
			
			return arr[0];
		}
		
		// If there is only one element left
        if (high == low) return arr[low];
 
        // Find mid
        int mid = low + (high - low)/2; /*(low + high)/2;*/
 
        // Check if element (mid+1) is minimum element. Consider
        // the cases like {3, 4, 5, 1, 2}
        if (mid < high && arr[mid+1] < arr[mid])
            return arr[mid+1];
 
        // Check if mid itself is minimum element
        if (mid > low && arr[mid] < arr[mid - 1])
            return arr[mid];
 
        // Decide whether we need to go to left half or right half
        if (arr[high] > arr[mid])
            return getmin(arr, low, mid-1);
        return getmin(arr, mid+1, high);

		
	}

}
