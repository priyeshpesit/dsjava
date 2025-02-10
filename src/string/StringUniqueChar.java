package string;



public class StringUniqueChar {

	public static void main(String[] args) {
		
		
		String sx = "abcdertb";
		
		StringUniqueChar str = new StringUniqueChar();
		
		
		System.out.println(str.determineUniqueChar(sx));
		
		// TODO Auto-generated method stub

	}

	private boolean determineUniqueChar(String sx) {
		
		if(sx.length()>128)
			return false;
		
		boolean bv[] = new boolean[256];
		
        for(int l = 0;l<sx.length();l++){
        	
        	int m = sx.charAt(l);
        	
        	if(bv[m])
        		return false;
        	
        	bv[m]= true;
        	
        }
        
        return true;
		
	}

}
