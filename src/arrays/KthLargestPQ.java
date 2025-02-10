package arrays;

import java.util.PriorityQueue;

public class KthLargestPQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int k = 4;
		
		int arr[] = {3 , 9 ,89 , 56 , 7 , 91 , 32};
		
		PriorityQueue<Integer> qu = new PriorityQueue<>(k);
		
		
		for(int i : arr) {
			
			qu.offer(i);
			
			if(qu.size()>k) {
				
				qu.poll();
			}
			
		}
		
		System.out.println(qu.peek());
		

	}

}
