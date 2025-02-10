package hackerank;

import java.util.Scanner;

public class ParityCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int A[][];

		Scanner scr = new Scanner(System.in);

		int N = scr.nextInt();
		boolean bool[] = new boolean[N];
		

		for (int i = 0; i < N; i++) {
			
			A = new int[10 ^ 18][10 ^ 18];
			int M = scr.nextInt();

			for (int j = 0; j < M; j++) {

				int K = scr.nextInt();
				int Z = scr.nextInt();
				int val = scr.nextInt();
				A[K][Z] = val;
               
			}
			
		
		}

	}

}
