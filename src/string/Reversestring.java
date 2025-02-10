package string;

public class Reversestring {

	public static void main(String args[]) {

		String str = "priyesh  bhaskar";

		//char st [] = reverse(str.toCharArray());
		
		String reverse = reverseRecursive(str);
		
		System.out.println(reverse);

	}

	private static String reverseRecursive(String str) {
		
		if(str.length()<2){
			return str;
		}
		
		return reverseRecursive(str.substring(1)) + str.charAt(0);
	}

	private static char[] reverse(char[] ch) {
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
		
		return ch;

	}

}
