package codechef;


import java.util.Scanner;

public class Sensors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		int noOftest = sc.nextInt();

		
		int i = 0;
		while (i < noOftest) {

			while (sc.hasNext()) {

				int noOfSensor = sc.nextInt();

				int j = 0;
				long A[] = new long[noOfSensor];
				while (j < noOfSensor) {

					A[j] = sc.nextLong();
					j++;

				}

				computeWhenSensorReset(A);
				break;
			}

			i++;

		}
		

		 

	}

	private static void computeWhenSensorReset(long[] a) {
		
	   long two[]  =  findTwoMax(a);
	   long lcm=0l;
	   long mult=0l;
	   for(int i=1 ; i<=two[1] ; i++){
		   
		   mult=two[0]*i;
		   
		   if(mult%two[1] ==0){
			   
			   lcm = mult;
			   break;
		   }
		   
	   }
	   
	   System.out.println(lcm);
		
		
		
	}

	private static long[] findTwoMax(long[] a) {

		long min1 = Integer.MAX_VALUE;
		long min2 = Integer.MAX_VALUE;
		;

		for (int i = 0; i < a.length; i++) {

			if (a[i] < min1) {
				min2 = min1;
				min1 = a[i];

			} else if (a[i] < min2) {
				min2 = a[i];

			}

		}

		return new long[] { min1, min2 };

	}

}
