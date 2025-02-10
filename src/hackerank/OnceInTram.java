package hackerank;
import java.util.*;

public class OnceInTram {
	
	

	static String onceInATram(int x) {
		// Complete this function

		String str = Integer.toString(x);

		char ch[] = str.toCharArray();

		int magicSum = 0;

		String first = "";

		for (int i = 0; i < 3; i++) {

			first = first + ch[i];
			magicSum += Integer.parseInt(Character.toString(ch[i]));

		}

		int othersum = 0;
		String strOther = "";

		for (int i = 3; i <= 5; i++) {

			strOther = strOther + ch[i];
			othersum += Integer.parseInt(Character.toString(ch[i]));

		}

		int deficit = magicSum - othersum;
		char[] nxt = strOther.toCharArray();

		StringBuffer sb = new StringBuffer(strOther);

		if (deficit == 0) {

			int k = Integer.parseInt(Character.toString(ch[4]));
			int k1 = Integer.parseInt(Character.toString(ch[5]));

			sb.replace(1, 2, Integer.toString(k + 1));
			sb.replace(2, 3, Integer.toString(k1 - 1));

		} else if (deficit < 0) {

			int i = 2;
			
		deficit= -deficit;
		
	     checkifSuff(nxt , magicSum , 0);
	     

			
		} else {

			int i = 2;

			while (deficit > 0) {

				int k = Integer.parseInt(Character.toString(nxt[i]));

				if ((9 - k) <= deficit) {

					sb.replace(i, i + 1, "9");

				} else {

					sb.replace(i, i + 1, Integer.toString(k + deficit));
				}

				deficit = deficit - (9 - k);
				i--;
			}

		}
		return first + sb.toString();

	}

    private static void checkifSuff(char[] nxt, int sum, int j) {
		
    	int k = Integer.parseInt(Character.toString(nxt[j]));
    	
    	
		
	}

	public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    int x = in.nextInt();
    String result = onceInATram(x);
    System.out.println(result);
    }


}
