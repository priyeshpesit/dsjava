package puzzles;

public class FirstUnique {

	public static void main(String args[]) {

		char arr[] = { 'a', 'b', 'c', 'd', 'r', 'j', 't', 'a', 'b'  , 'c' , 'd'};
		int k = arr.length;
		Boolean freq[] = new Boolean[k];

		for (int i = 0; i < arr.length; i++) {
			freq[i] = false;
			for (int j = i; j < arr.length - 1; j++) {
				if (arr[i] == arr[j+1]) {
					freq[i] = true;
					
					break;
				}

			}

		}
		for (int n = 0; n < freq.length; n++) {
			if (freq[n] == false) {
				System.out.println("the first unique char is" + arr[n]);
				break;
			}

		}

	}
}
