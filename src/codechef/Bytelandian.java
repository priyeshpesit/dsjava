package codechef;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import OwnImplementation.ArraiList;

/*In Byteland they have a very strange monetary system.

Each Bytelandian gold coin has an integer number written on it. A coin n can be exchanged in a bank into three coins: n/2, n/3 and n/4.
 But these numbers are all rounded down (the banks have to make a profit).

You can also sell Bytelandian coins for American dollars. The exchange rate is 1:1. But you can not buy Bytelandian coins.

You have one gold coin. What is the maximum amount of American dollars you can get for it?
Input

The input will contain several test cases (not more than 10). Each testcase is a single line with a number n, 0 <= n <= 1 000 000 000. It is the number written on your coin.
Output

For each test case output a single line, containing the maximum amount of American dollars you can make.
Example

Input:
12
2

Output:
13
2

You can change 12 into 6, 4 and 3, and then change these into $6+$4+$3 = $13.
 If you try changing the coin 2 into 3 smaller coins, you will get 1, 0 and 0, and later you can get no more than $1 out of them. 
 It is better just to change the 2 coin directly into $2. */

import java.util.*;
import java.lang.*;
import java.io.*;

/* Name of the class has to be “Main” only if the class is public. */
public class Bytelandian {
	static long mem[] = new long[1000000];

	public static  long Coin(long n) {
		//System.out.println("Recurse called for n " + n);
		if (n == 0)
			return 0;
		else if (n < 12)
			return n;
		else {
			if (n < 1000000) {
				if (mem[(int) n] > 0)
					return mem[(int) n];
			}
			long m = Coin(n / 2) + Coin(n / 3) + Coin(n / 4);
			if (n < 1000000)
				mem[(int) n] = m;
			return m;
		}
	}

	public static void main(String[] args) throws java.lang.Exception {
		// your code goes here
		Scanner sc = new Scanner(System.in);
		while (sc.hasNextLong()) {
			long n = sc.nextLong();
		
			long r = Coin(n);
			System.out.println(r);
		}
	}
}
