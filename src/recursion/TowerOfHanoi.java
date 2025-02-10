package recursion;

public class TowerOfHanoi {

	public static void main(String[] args) {
		
		
		solveTowerHanoi(5 , 'A' , 'B' , 'C');

	}

	private static void solveTowerHanoi(int i, char from , char aux, char to) {
		
		if (i ==1 ){
			
			System.out.println("Plate 1 from " + from + " to " + to);
			return;
		}
		
		solveTowerHanoi(i-1 , from , to , aux);
		System.out.println("Plate "+i+" from " + from + " to " + to);
		solveTowerHanoi(i-1 , aux , from  , to);
		
		
		
	}

}
