package arrays;

public class Largest {
	
	
	public static void main (String args[]){
		
		int arr[] = {7,109,11,17,16,4,67};
		
		int large=arr[0];
		
		for (int i=1;i<arr.length;i++){
		
			if(arr[i]  > large){
				large=arr[i];
			}
		}
		
		
		System.out.println("largets " + large);
	}

}
