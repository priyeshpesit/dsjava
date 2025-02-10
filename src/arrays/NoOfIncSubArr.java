package arrays;

public class NoOfIncSubArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]={9,8,7,6,19,23,27};
		
		int count=0;
		int k=0;
		int temp=0;
		
		for(int i=0;i<a.length;i++){
			
			k=i;
			
			while(k<a.length-1 && a[i]<a[k+1] && temp<a[k+1] ){
				temp=a[k+1];
				count++;
				k++;
			}
			temp=Integer.MIN_VALUE;
			
		}
		
		System.out.println("Inc sub array " + count);
		
		

	}

}
