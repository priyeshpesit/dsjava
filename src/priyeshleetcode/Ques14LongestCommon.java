package priyeshleetcode;


class Ques14LongestCommon {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==0)return "";
        String prefix=strs[0];
        for(int i=1;i<strs.length;i++){
            while(strs[i].indexOf(prefix)!=0){
                prefix=prefix.substring(0,prefix.length()-1);
                
                }
            
        }
        return prefix;
    }

    public static void main(String[] args) {
        Ques14LongestCommon ques = new Ques14LongestCommon();
        String [] strs = {"flower" , "flow" , "fl"};
        System.out.println(ques.longestCommonPrefix(strs));
        



    }
}