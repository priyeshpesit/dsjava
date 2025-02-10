package arrays;

public class KthElementInArray {

	public static void main(String[] args) {

	    int array[] = {4,2,1,7,5,3,8,10,9,6};
	    int n =array.length;
	    quick_sort(array,0, n, 4);


	}
	
	
	
   static 	void swap(int a, int b){

	    int temp = a;
	    a = b;
	    b = temp;

	}
	static int partition(int A[], int start, int end){
	    int i= start+1;
	    int j = i;
	    int pivot = start;
	    for(; i<end; i++){
	        if(A[i]<A[pivot]){
	            swap(A[i],A[j]);
	            j++;
	        }
	    }
	    if(j<=end){
	        swap(A[pivot],A[j-1]);
	    }
	    for(i=0;i<10;i++){
	        System.out.print(A[i]);
	    }
	    System.out.println("\n");
	        return j;
	}

	static void quick_sort(int A[], int start, int end, int K){
	    int part ;
	    if(start <end) {
	        part  =  partition(A, start, end);
	            if(part == K-1){
	                System.out.println("kth smallest element :  "  + A[part]);
	            }
	        if(part>K-1){
	            quick_sort(A, start,part, K);
	        }
	        else{
	            quick_sort(A, part+1, end, K);
	        }
	    }
	    return;
	}
	/* Driver program for the function written above */


}
