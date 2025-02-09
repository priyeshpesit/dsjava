import java.util.HashMap;
import java.util.Map;

public class LongestSubstringwithoutrepeatingcharacters {
    public int lengthOfLongestSubstring(String s) {
         Map<Character, Integer> map = new HashMap<>(); // current index of character
        // try to extend the range [i, j]
        int start = 0;
        int result = 0;

        for(int i=0; i < s.length(); i++ ){
            if(map.containsKey(s.charAt(i)) && map.get(s.charAt(i)) >= start){
                start = map.get(s.charAt(i)) + 1;
            }
            map.put(s.charAt(i), i);
            result = Math.max(result, i - start + 1);
        }
        return result;

    }

    public static void main(String[] args) {
        LongestSubstringwithoutrepeatingcharacters s = new LongestSubstringwithoutrepeatingcharacters();
        System.out.println(s.lengthOfLongestSubstring("abcdabcdefcbb"));

    }
}