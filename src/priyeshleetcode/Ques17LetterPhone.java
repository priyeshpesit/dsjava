package priyeshleetcode;

import java.util.*;

public class Ques17LetterPhone {

        List<String> ans = new ArrayList<>();
        String[] keyPad = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    
        public List<String> letterCombinations(String digits) {
            if (digits.length() == 0) return ans;
            backtrack(digits, 0, new StringBuilder(digits));
            return ans;
        }
    
        void backtrack(String digits, int i, StringBuilder sb) {
            if (i == digits.length()) {
                ans.add(sb.toString());
                return;
            }
            int d = digits.charAt(i) - '0';
            for (char c : keyPad[d].toCharArray()) {
                sb.setCharAt(i, c);
                backtrack(digits, i+1, sb);
            }
        }
    
    public static void main(String[] args) {
        Ques17LetterPhone ques16LetterPhone = new Ques17LetterPhone();
        System.out.println(ques16LetterPhone.letterCombinations("23"));
        ;
    }
}
