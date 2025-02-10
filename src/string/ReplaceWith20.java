package string;


public class ReplaceWith20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String sd = "Priyesh B haska r                       ";

		//replace(sd.toCharArray() , 16);
		
		System.out.println(replace(sd.toCharArray() , 17));

	}

	private static char[] replace(char[] ch, int length) {
		// TODO Auto-generated method stub
		int spacecount = 0;
		for (int i = 0; i < length; i++) {

			if (ch[i] == ' ') {
				spacecount++;
			}
		}
		
		int newLength= length + spacecount*2;
		
		ch[newLength]='\0';
		for(int i=length-1;i>=0;i--){
			
			if(ch[i]==' '){
				ch[newLength-1]='0';
				ch[newLength-2]='2';
				ch[newLength-3]='%';
				newLength=newLength-3;
			}
			
			else{
				ch[newLength-1]=ch[i];
				newLength=newLength-1;
			}
		}

		  return ch;
	}

}
