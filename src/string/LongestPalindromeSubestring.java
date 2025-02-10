package string;

public class LongestPalindromeSubestring {

    String str="";

    public String longestPalindrome(String s) {
        int maxlen=0;
        for(int i=0;i<s.length();i++){
            for(int j = i+1;j<s.length();j++){
                if(ispalindrom(s.substring(i,j+1))){
                    if(s.substring(i,j+1).length() > maxlen){
                        str = s.substring(i,j+1);
                        maxlen = str.length();
                    }
                   
                }
            }
            
        }
        return str;
        
    }
    
    public boolean ispalindrom(String str){
        
        int p=0;
        int q = str.length()-1;
        
        while(p<q){
            if(str.charAt(p)!=str.charAt(q)){
                return false;
            }
            p++;
            q--;
            
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Result");
        LongestPalindromeSubestring obj = new LongestPalindromeSubestring();
        System.out.println("Result");
        System.out.println(obj.longestPalindrome("ac"));
        }
    
}
