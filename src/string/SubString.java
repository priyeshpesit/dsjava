package string;

import java.util.HashSet;
import java.util.*;

class SubString
{
   public static void main(String args[])
   {
      String string, sub;
      int i, c, length;
 
      Scanner in = new Scanner(System.in);
      System.out.println("Enter a string to print it's all substrings");
      string  = in.nextLine();
 
      length = string.length();   
      
      char cbn = 'a';
      
      System.out.println((int)cbn);
      
      
 
      System.out.println("Substrings of \""+string+"\" are :-");
 
      for( c = 0 ; c < length ; c++ )
      {
         for( i = 1 ; i <= length - c ; i++ )
         {
            sub = string.substring(c, c+i);
            System.out.println(sub);
         }
      }
   }
}
 
/*public class SubString {
	
	
	public static void main(String... ar) {
		Set<String> s = new HashSet<String>();
		printSubString("abcd", s);
	}
	
	static void printSubString(String s, Set<String> set) {
		if(!set.contains(s)) {
			if(s.length() == 1) {			
				System.out.println(s);
				set.add(s);
			} else {
				for(int i=0; i<(s.length()); i++) {
					if(i==0) {
						printSubString(s.substring(i+1, s.length()), set);
					} else if(i == (s.length()-1)) {
						printSubString(s.substring(0,i), set);
					} else {
						printSubString(s.substring(0,i) + s.substring(i+1, s.length()), set);
					}
				}
				System.out.println(s);
				set.add(s);
			}
		}
	}
}*/