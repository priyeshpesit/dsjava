package amzn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

public class SlidingWindowMaximum {
    // DO NOT MODIFY THE LIST. IT IS READ ONLY
    // Uses a doubled ended queue. When going through the array we only care about the
    // largest elemets we receive. Any smaller element that came before the current 
    // one is no longer required. Essentially our queue must always be in decending order.
    public static ArrayList<Integer> slidingMaximum(final List<Integer> A, int B) {
        
    	
    	  ArrayList<Integer> result = new ArrayList<Integer>();
    	  Deque<Integer> window = new LinkedList<Integer>();
      
        for (int i = 0; i < A.size(); i++) {
            int val = A.get(i);
            // Remove all elements smaller than the current one from the queue
            while (!window.isEmpty() && val >= A.get(window.getLast())) {
                window.removeLast();
            }
            // Add the current element's index to the queue. It is important that we
            // store the indicies rather than the values.
            window.add(i);
            // The first element of the queue is always the largest. If the index of 
            // this number is smaller than the window's stating index then we remove it
            if (window.getFirst() < (i + 1) - B) {
                window.removeFirst();
            }
            // Ignores the first few interations
            if (i >= B - 1)
                result.add(A.get(window.getFirst()));
        } 
        return result;
    
}
    public static void main(String[] args) {
    	System.out.println(slidingMaximum(Arrays.asList(1, 3, -1, -3, 5, 3, 6, 7) , 3));
	}
}
