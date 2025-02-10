package pattern;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        
        int i,j,k,n = sc.nextInt();
        
        for(i=0;i<n;i++){
          
            for(j=n-1;j>i;j--){
                System.out.print(" ");
            }
            for(k=0;k<=i;k++)
                System.out.print("#");
           System.out.println(); 
        }
        
    }
}

//My Solution



/*import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int i =0;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb1 = new StringBuilder();
        while(i<n-1){
          
            sb.append(" ");
            i++;
          
        }
        
        
        for(int j =0 ;j<n ; j++){
            sb1.append("#");
            
            System.out.println(sb.toString() + sb1.toString());
            
            if(sb.length()>0)
            sb.deleteCharAt(n-2-j);
        }
        
        
    }
}

*/