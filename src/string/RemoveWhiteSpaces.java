package string;

import java.util.Arrays;

public class RemoveWhiteSpaces {

	public static void main(String[] args) {

		
		String str = "   Hello  Gu  ys h o w a re y   ou";
		
		
		char ch []= str.toCharArray();
		
		int j = 0;
		
		
		for ( int i = 0 ; i< ch.length ; i++){
			
			
			if (ch[i] == ' '){
				
				j++; 
			}
			else {
				
				ch[i-j] = ch[i];
			}
			
		}
		
		ch = Arrays.copyOf(ch, ch.length - j);
		
		
		System.out.println(new String(ch));
		
		

	}

}
