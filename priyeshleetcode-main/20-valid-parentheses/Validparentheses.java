import java.util.HashMap;
import java.util.Map;
import java.util.Stack;


public class Validparentheses {
    public boolean isValid(String str) {
        Stack<Character> stack = new Stack<>();
        Map<Character,Character> map = new HashMap<>();
        map.put('(' , ')');
        map.put('[' , ']');
        map.put('{' , '}');
        for(char s: str.toCharArray()){
            if(map.containsKey(s)){
                stack.push(s);
            }else {
                if(stack.isEmpty() || map.get(stack.pop())!=s)
                    return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        var s = new Validparentheses();
        System.out.println(s.isValid("([{}])"));
    }
}