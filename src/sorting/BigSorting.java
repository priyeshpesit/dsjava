package sorting;

import java.util.*;

public class BigSorting {

	public static void main(String[] args) {
		
		  Scanner in = new Scanner(System.in);
	        int n = in.nextInt();
	        String[] unsorted = new String[n];
	        for(int unsorted_i=0; unsorted_i < n; unsorted_i++){
	            unsorted[unsorted_i] = in.next();
	            
	        }
	        
	        quickSort(unsorted , 0 , unsorted.length-1);
	        
	        System.out.println(Arrays.toString(unsorted));
	       

	}

	private static void quickSort(String[] unsorted , int start , int end) {
	
		int i = start;
		int j = end;
		
		int mid = (start+end)/2;
		
		String pivot = unsorted[mid];

		while(i < j){
			
			
			while(test(unsorted[i] , pivot)){
				
				 i++;
			}
			
			while(test(pivot , unsorted[j] )){
				
				j--;
			}
			
            if (i <= j) {
                exchangeNumbers(unsorted ,i, j);
                //move index to next position on both sides
                i++;
                j--;
            }
        }
        // call quickSort() method recursively
        if (start < j)
            quickSort(unsorted , start, j);
        if (i < end)
            quickSort(unsorted ,i, end);
		}
	


	private static void exchangeNumbers(String[] unsorted, int i, int j) {

        String temp = unsorted[i];
        unsorted[i] = unsorted[j];
        unsorted[j] = temp;
		
	}

	private static boolean test(String str, String pivot) {

		int len1 = str.length();
		int len2 = pivot.length();

		if (len1 < len2)
			return true;

		if (len2 > len1)
			return false;

		if (len1 == len2) {
			int k = 0;
			char v1[] = str.toCharArray();
			char v2[] = pivot.toCharArray();
			while (k < len1) {

				int c1 = Integer.parseInt(Character.toString(v1[k]));
				int c2 = Integer.parseInt(Character.toString(v2[k]));

				if (c1 != c2) {

					if (c1 < c2) {
						return true;
					} else {

						return false;
					}
				}

				k++;
			}

		}

		return false;

	}
	
	
 

}
