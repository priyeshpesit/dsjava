class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        var sb = new StringBuilder();
        
        char chArray[] = strs[0].toCharArray();
        int index=0;
        
        for(char ch : chArray) {
            
            for(var i=0;i<strs.length;i++){
                if(index>=strs[i].length()){
                    return sb.toString();
                    
                }
                if(!(ch == strs[i].charAt(index))){
                    return sb.toString();
                } 
            }
            
            sb.append(ch);
            index++;
            
        }
        
        return sb.toString();
    }
}