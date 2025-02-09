class Solution {
    public String convertToTitle(int n) {
       String res="";
        while(n>0){
            int x = n%26;
            if(x==0){
                x=26;
                n-=26;
            }
            res = (char)(64+x)+res;
            n/=26;
        }
        return res;
    }
}