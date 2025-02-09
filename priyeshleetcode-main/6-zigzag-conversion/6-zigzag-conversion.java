// class Solution:
//     def convert(self, s: str, numRows: int) -> str:
//         if numRows==1:
//             return s
//         zigzag = [[] for _ in range(numRows)]
//         row=0
//         direction=-1
//         for c in s:
//             zigzag[row].append(c)
//             if row ==0 or row==numRows-1:
//                 direction = -direction
//             row +=direction
            
//         return "".join([c for r in zigzag for c in r])
                
class Solution {
    public String convert(String s, int numRows) {

        if (numRows == 1) return s;

        StringBuilder ret = new StringBuilder();
        int n = s.length();
        int cycleLen = 2 * numRows - 2;

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j + i < n; j += cycleLen) {
                ret.append(s.charAt(j + i));
                if (i != 0 && i != numRows - 1 && j + cycleLen - i < n)
                    ret.append(s.charAt(j + cycleLen - i));
            }
        }
        return ret.toString();
    }
}