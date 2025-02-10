package string;

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        
             Scanner in = new Scanner(System.in);
             int  s = in.nextInt();
        
             int arr[] = new int[s];
        
              for(int i =0 ; i<s ; i++){
                  
                  arr[i] = in.nextInt();
              }
        
              int pos,zero,neg;
              pos=zero=neg=0;
        
               for(int i : arr){
                   
                   if(i > 0){
                       pos ++;
                   } else if(i ==0){
                       
                       zero++;
                   } else {
                       
                       neg++;
                   }
               }
        
       
        
            System.out.printf("%.6f %n",(float)pos/s);
            System.out.printf("%.6f %n",(float)neg/s);
            System.out.printf("%.6f %n",(float)zero/s);
        
             
    }
    
    
}
