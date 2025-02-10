package hackerank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class MonkNotMonk {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        Scanner scr = new Scanner(System.in);
        

        
        int N= scr.nextInt();
        int M = scr.nextInt();
        
         long monk[] = new long[N];
         long notMonk[] = new long[M];
         
         
         for(int i = 0; i <N ; i++){
        	monk[i] = scr.nextLong();
         }
        
         
         for(int i =0; i<M;i++){
        	 notMonk[i] = scr.nextLong();
         }
        
        
         int sumMonk = getSum(monk, notMonk, N, M);
         int sumNotMonk = getSum(notMonk, monk, M, N);
         
     
      
          if(sumMonk ==  sumNotMonk){
        	  
        	  System.out.println("TIE");
          }
         
          else {
           String result = sumMonk > sumNotMonk ? "MONK"  : "!MONK";
           
           if(result.equals("MONK")){
        	   System.out.println(result + " "  + (sumMonk - sumNotMonk));
           }
           else
           System.out.println(result + " "  + (sumNotMonk - sumMonk));

	}
	}

	
	    public static int getSum (long A[] , long B[] , int N , int M){
	    	
	        int sumMonk=0;
	     
	         
	         for(int i =0; i<N ; i++){
	        	 
	        	 int fMonk=0;
	        	 int gMonk=0;

	        	 
	        	 for(int j=0; j <M;j++){
	        		 
	        		   if(A[i] < B[j]){
	        			   
	        			   fMonk++;
	        			  
	        		   }
	        		   
	        		   else if (A[i] > B[j]){
	        			   
	        			   gMonk++;
	        		
	        			   
	        		   }
	        		   
	              	 sumMonk = sumMonk + fMonk*gMonk;
	       
	        		   
	        	 }
	    	
	    	
	    }
	        return sumMonk;
	
}
}
