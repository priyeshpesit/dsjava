package codechef;



import java.util.Scanner;
import java.util.stream.LongStream;

/*Shridhar wants to generate some prime numbers for his cryptosystem. Help him! Your task is to generate all prime numbers between two given numbers.
 Input

 The first line contains t, the number of test cases (less then or equal to 10). Followed by t lines which contain two numbers m and n (1 <= m <= n <= 1000000000, n-m<=100000) separated by a space.
 Output

 For every test case print all prime numbers p such that m <= p <= n, one number per line. Separate the answers for each test case by an empty line.
 Example

 Input:
 2
 1 10
 3 5

 Output:
 2
 3
 5
 7

 3
 5
 */

public class GeneratePrime {

	public static void main(String[] args) {
		
		//BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		
		Scanner scr = new Scanner(System.in);
		
		int iter =  scr.nextInt();
		int i=0;
		while(i<iter){

		long start = scr.nextLong();
		long end = scr.nextLong();
		partitionPrimes( start , end);
		
		//list.forEach(System.out::println);
		
		i++;
		
		}

		//System.out.println(System.nanoTime() - start);

	}

	public static void partitionPrimes(long start , long end) {
		LongStream.rangeClosed(start, end).filter(GeneratePrime::isPrime).forEach(System.out::println);
	}

	public static boolean isPrime(long candidate) {
		long candidateRoot = (int) Math.sqrt((double) candidate);
		return LongStream.rangeClosed(2, candidateRoot).noneMatch(i -> candidate % i == 0);
	}

}



/*class PrimeNumbers{
	   public static void main(String args[]){
		   Scanner in = new Scanner(System.in);
		   int num_testlines = in.nextInt();
	       int[] array1 = new int[10];
		   int[] array2 = new int[10];
		   int j=0;
		   boolean result = false;
		   PrimeNumbers obj = new PrimeNumbers();
		   for(int i=0;i<num_testlines;i++){
			   array1[i]=in.nextInt();
			   array2[i]=in.nextInt();
		  	 }
		   for(int i=0;i<num_testlines;i++)
		   {
			    j=0;
			    for(int k=array1[i] ; k<=array2[i] ; k++)  {
	              
					   result = obj.checkPrime(k);	
				    if(result)
					{  System.out.println(k);
						j++;
					}
			}
			  System.out.println();
		   }}
	   public boolean checkPrime(int n)
	   {
		   if(n==1)
		   {
			   return false;
		   }
	        if(n==2)
			{
				return true;
			}
	        int a = (int)Math.sqrt(n);		
		   for(int j=2 ; j<= a ;j++)
		   {
			   if(n%j==0)
				   return false;
		   }
		   return true;
		}
	 
	} */
