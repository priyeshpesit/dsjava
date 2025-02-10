package hackerank;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;


class TestClass {
    public static void main(String args[] ) throws Exception {
        /*
         * Read input from stdin and provide input before running
         */
        Scanner scr = new Scanner(System.in);
      
        int N = scr.nextInt();
       int M = scr.nextInt();
        int A[][] = new int[N][M];
        for (int i = 0; i < N; i++) {
             for(int j =0;j<M;j++){
             	
             	A[i][j] = scr.nextInt();
             }
        }
        
        for (int i=0; i <M ; i++){
        	
        	for(int j=0;j<N;j++){
        		
        		System.out.print(A[j][i] +" ");
        	}
        	System.out.println();
        }
       
    }
}

