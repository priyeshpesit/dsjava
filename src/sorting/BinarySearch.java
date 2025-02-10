package sorting;

import java.util.*;

public class BinarySearch {

	public static void main(String[] args) {
		

        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        
        	Scanner in = new Scanner(System.in);
	        int search = in.nextInt();
             int num = in.nextInt();
             int arr [] = new int[num];
        
            for(int i = 0; i <  num ; i++){
                
                arr[i] = in.nextInt();
            }
        
            int low=0 , high=num;
           
        
            while(low < high){
                 int mid = (low+high)/2;
                
                 if(arr[mid] == search){
                     System.out.println(mid);
                     break;
                 }
                 else if( search < arr[mid]){
                     
                    
                     high= mid-1;
                 } else if(search > arr[mid]){
                     
                     low = mid+1;
                 }
                
                
            }
        
        
    }

	}


