package priyeshleetcode;

import java.util.Arrays;

public class Ques88MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int index = m+n-1;
        
        m=m-1;
        n=n-1;
        int min = Math.min(m,n);
        
       while(min>=0)
       {
            if(m>=0 && nums1[m]>nums2[min]){
                nums1[index] = nums1[m];
                m--;
            }else{
                nums1[index] = nums2[min];
                min--;
            }
            index--;
            
        }
        
        
    }
    public static void main(String[] args) {
        int [] arr1 = {1,2,3,0,0,0};
        int [] arr2 = {2,5,6};

        merge(arr1, 3, arr2, 3);
        System.out.println(Arrays.toString(arr1));
    }
    
}
