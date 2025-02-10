package arrays;

import java.util.*;

public class DiagonalSum {

	public static void main(String[] args) {
	
        Scanner scr = new Scanner(System.in);
        
        int N = scr.nextInt();
        
        int arr [][] = new int[N][N];
        
        for(int i =0;i < N ; i++){
            
            for(int j = 0 ; j<N ; j++){
                
                arr[i][j] = scr.nextInt();
                
            }
        }
        
        int pdSum = 0;
        int sdSum = 0;
    
        for(int i =0 ; i<N ; i++){
            
            pdSum = pdSum + arr[i][i];
        }
        
        for(int i = N-1 , j=0 ; i>=0 && j<N ; i-- , j++  ){
            
            sdSum = sdSum + arr[i][j];
            
        }
        
        System.out.println(Math.abs(pdSum - sdSum));
		
		

	}

}
