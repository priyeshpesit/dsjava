package string;

import java.util.*;

public class TimeConversion {
	


	static String timeConversion(String s) {

		if (s.charAt(s.length() - 2) == 'A') {

			String hr = s.substring(0, 2);

			int hrInt = Integer.parseInt(hr);

			if (hrInt == 12) {

				return "00" + s.substring(2, s.length() - 2);

			} else {

				return s.substring(0, s.length() - 2);
			}

		} else if(s.charAt(s.length() - 2) == 'P'){
			
			String hr = s.substring(0, 2);

			int hrInt = Integer.parseInt(hr);
			
			if (hrInt == 12) {
				
				return s.substring(0, s.length() - 2);
				
			} else {
				
				String val = String.valueOf(12+hrInt);
				
			return	val + s.substring(2, s.length() - 2);
			}

			
			
			
		}

		return null;
	}

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        String result = timeConversion(s);
        System.out.println(result);

}
    
}
