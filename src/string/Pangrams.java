package string;

import java.util.*;

public class Pangrams {

	public static void main(String[] args) {
	
		

        Scanner in = new Scanner(System.in);
	        String str = in.nextLine();
	        
	        char ch [] = str.toCharArray();
      
          Set<Character> set = new HashSet<Character>();
      
          for( char c : ch){
              
              if( !(c == ' '))
              set.add(Character.toLowerCase(c));
          }
      
         if(set.size()==27)
             System.out.println("panagram");
         else
             System.out.println("not panagram");

	}

}
