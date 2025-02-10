package numbers;

/*
Define and implement a function that takes two binary numbers represented as strings and returns their sum as another 
binary number which is again represented as a string. The result should not have any leading zeroes. In case the result 
is zero, it should be the string "0".
Input:
Wrap your function defined and implemented above into a program which should read lines from standard input and write 
the result in the standard output. Your program should read from standard input the two numbers separated by a space.
Output:
For each pair of binary numbers in the input invoke the function defined in the description and then print a line to 
standard output with the result. Each result should be displayed on separate line on the standard output.

eg:-
input : 111 1
output: 1000
 */


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


//Binary Sum
public class BinaryNoSum {

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		//String s = in.readLine();
		String binStr[] = in.readLine().split("\\s+");
		if(binStr.length >= 2){
			BinaryNoSum t = new BinaryNoSum();
			//		String add = t.addBinary("111", "1");
			//		String add = t.addBinary("001", "1");
			String add = t.addBinaryNumber(binStr[0], binStr[1]);
			System.out.println(add);
		}
	}

	public String addBinaryNumber(String a, String b) {
		int la = a.length()-1;
		int lb = b.length()-1;

		int max = Math.max(la, lb) +1;

		StringBuilder sum = new StringBuilder("");
		int carry = 0;

		for(int i = 0; i < max; i++){
			int m = getBit(a, la - i);
			int n = getBit(b, lb - i);
			int add = m + n + carry;
			sum.append(add % 2);
			carry = add / 2;
		}

		if(carry == 1)
			sum.append("1");

		int sum1 = Integer.parseInt(sum.reverse().toString());
		//        System.out.println(sum1);
		//        return sum.reverse().toString();
		return String.valueOf(sum1);

	}

	public int getBit(String s, int index){
		if(index < 0 || index >= s.length())
			return 0;

		if(s.charAt(index) == '0')
			return 0;
		else
			return 1;

	}
}

