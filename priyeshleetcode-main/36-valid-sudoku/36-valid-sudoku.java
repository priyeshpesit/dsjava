class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Set<String> seen = new HashSet<>();
        
        for(int i=0;i< board.length;i++){
            for(int j=0;j<board[i].length;j++){
                char curr_val = board[i][j];
                if(curr_val !='.'){
                    if(!seen.add(curr_val + " found in row " + i) 
                      || !seen.add(curr_val + " found in col " + j)
                      || !seen.add(curr_val + " found in row " + i/3 + "col " + j/3)){
                        return false;
                    }
                      
                      
              
                }
            }
        }
        return true;
    }
}