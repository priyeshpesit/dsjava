package pattern;

import java.util.Arrays;
import java.util.Random;

public class Arrayinsert {
	
	
	public static void main(String args[]){
		
		Random rd = new Random();
		int arr[] = new int[20];
		
		for(int i=0 ; i<arr.length-5; i ++){
			
			arr[i] = i;
		}
		
		System.out.println(Arrays.toString(arr));
		
		insert(arr , 23 , 7);
		
		System.out.println(arr.length);
		
		System.out.println(Arrays.toString(arr));
		
	}

	private static void insert(int[] arr, int i, int j) {
		
		for( int k = j+1 ; k<arr.length ; k++){
			
			  arr[k] = arr[k-1];
		}
		// TODO Auto-generated method stubi
		arr[j] = i;
		
	}

}
