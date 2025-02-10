package priyeshleetcode;

public class Ques05 {

    public String longestPalindrome(String s) {
          if(s.length()==1)return s;
          int length=0;
          int start=0 , end=0;
        for(int i=0; i < s.length() ; i++){
             
            int len1 = expand(s,i,i);
            int len2 = expand(s , i , i+1);
            length = Math.max(len1 , len2);
            if(length> end-start){
                start = i - (length-1)/2;
                end = i + length/2;
            }
            
            
        }
        
        return s.substring(start , end+1);
        }
      
      public int expand(String str , int left , int right){
          
          while(left>=0 && right < str.length() && str.charAt(left) == str.charAt(right)){
              left--;
              right++;
              
          }
          return right - left -1;
          
          
      }
      
      public static void main(String[] args) {
          Ques05 ques05 = new Ques05();
          System.out.println(ques05.longestPalindrome("babad"));
      }
     
  
  }