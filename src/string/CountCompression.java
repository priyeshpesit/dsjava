package string;

/* Implement a method to perform basic string compression using counts od repeated characters .
 * For Ex :  aabccccaaa -> a2b1c5a3 .If the compressed string would not become smaller than original string
 * your methos should return orig string . You can assume  strinh has only upp and lower case [a-z]
 */

public class CountCompression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String df =/* "aaaabcccddrrtt"; */ "abc";
		
		int size = chksize(df);
		
		if(size>df.length()){
			System.out.println(" Original String is less size");
		}

		countcompression(df);

	}

	private static int chksize(String df) {
		
		char last = df.charAt(0);
		int count=1;
		int size=0;
		for(int i=1;i<df.length();i++){
			
			if(df.charAt(i) == last){
			count++;
			}
			else {
				last = df.charAt(i);
				size+=1+String.valueOf(count).length();
				count=1;
				
			}
		}
		
		size+=1+String.valueOf(count).length();
		
		
		return size;
		
	}

	private static void countcompression(String df) {
		// TODO Auto-generated method stub

		// char cv [] = df.toCharArray();
		int count = 1;
		StringBuffer bf = new StringBuffer();

		char last = df.charAt(0);

		for (int i = 1; i < df.length(); i++) {
			char tr = df.charAt(i);
			if (tr == last) {
				count++;

			} else {
				bf.append(last);
				// bf.append(cv[i]);
				bf.append(count);
				last = df.charAt(i);
				count = 1;

			}

		}

		bf.append(last);
		bf.append(count);

		System.out.println(bf.toString());

	}

}
