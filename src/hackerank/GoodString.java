package hackerank;

import java.io.BufferedReader;
import java.io.InputStreamReader;
/*
//import for Scanner and other utility classes
import java.util.*;
*/
 
class GoodString {
	static int numOp(String str) {
		if (str.length() < 2) {
			return -1;
		}
		int index = 0;
		int min = Integer.MAX_VALUE;
		while (index < min && index < str.length()) {
			int lastOcc = lastOccurrence(str.charAt(index), str, index);
			if (lastOcc == -1) {
				index++;
				continue;
			}
			int ops = index + str.length() - (lastOcc + 1);
			min = min < ops ? min : ops;
			index++;
		}
		if (min == Integer.MAX_VALUE) {
			return -1;
		} else {
			return min;
		}
	}
	
	static int lastOccurrence(char ch, String str, int index) {
		for (int i=str.length()-1; i>index; i--) {
			if (Character.compare(str.charAt(i), ch) == 0) {
				return i;
			}
		}
		return -1;
	}
	
    public static void main(String args[] ) throws Exception {
        /*
         * Read input from stdin and provide input before running
         * Use either of these methods for input
 
        //BufferedReader*/
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        int T = Integer.parseInt(line);
		/*
        //Scanner
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();
 
        for (int i = 0; i < N; i++) {
            System.out.println("hello world");
        }
        */
        for (int i=0; i<T; i++) {
        	String str = br.readLine();
        	int res = numOp(str);
        	System.out.println(res);
        }
    }
}









/*package hackerank;

import java.util.Scanner;

public class GoodString {

	public static void main(String[] args) {
		
		
		Scanner scr = new Scanner(System.in);
		
		int num = scr.nextInt();
		scr.nextLine();
		
		int i =0;
		
		while (i < num) {

			String str = "";

			while (scr.hasNext()) {

				str = scr.nextLine();

				// System.out.println("S tring s " + str);

				String revString = reverse(new String(str).toCharArray());

				int count = countMinOper(str, revString);

				System.out.println(count);

			}

			i++;
		}

	}
	
	
	private static int countMinOper(String str, String revString) {

		int len = str.length();
		char chorig[] = str.toCharArray();
		char rev[] = revString.toCharArray();
		int result = 0;
		for (int i = 0; i < len; i++) {

			int count = 0;
			char ch = chorig[i];

			for (int j = 0; j < len; j++) {
				char chR = rev[j];

				if (i + j != len-1 && ch == chR) {

					return count+i;
				} else
					count++;
			}

		}
		return -1;
	}


	private static String reverse(char[] ch) {
		// TODO Auto-generated method stub

		int end = ch.length - 1;
		char tmp;

		int start = 0;

		while (start < end) {

			tmp = ch[end];
			ch[end] = ch[start];
			ch[start] = tmp;
			start++;
			end--;

		}
		
		return new String(ch);

	}

}
*/