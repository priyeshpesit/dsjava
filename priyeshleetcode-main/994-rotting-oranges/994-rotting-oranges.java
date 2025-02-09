class Solution {
    
    public static final int EMPTY = 0;
    public static final int FRESH = 1;
    public static final int ROTTEN = 2;
    
    public static final int[][] DIRS = {{-1,0},{1,0},{0,-1},{0,1}};
    
    public int orangesRotting(int[][] grid) {
        
        int minMinutes = 0;
        int freshCount = 0;

        Queue<int[]> queue = new LinkedList<>();
        
        for(int row=0; row<grid.length; row++) {
            for(int col=0; col<grid[row].length; col++) {
                
                if(grid[row][col] == ROTTEN) {
                    queue.offer(new int[] {row, col});
                }
                
                if(grid[row][col] == FRESH) {
                    freshCount++;
                }
            }
        }

        // levels
        int time = 0;
        
        while(!queue.isEmpty() && freshCount > 0) {
            
            int size = queue.size();
            
            for(int i=0; i<size; i++) {
                
                int[] cell = queue.poll();
                int row = cell[0];
                int col = cell[1];

                for(int[] dir : DIRS) {
                    int nextRow = row + dir[0];
                    int nextCol = col + dir[1];
                    
                    if(nextRow >=0 && nextRow < grid.length && 
                       nextCol >=0 && nextCol < grid[row].length && 
                       grid[nextRow][nextCol] == FRESH) {
                        
                        grid[nextRow][nextCol] = ROTTEN;
                        queue.offer(new int[] {nextRow, nextCol});
                        freshCount--;
                    }

                }                
            }
            
            time++;

        }
        
        return (freshCount == 0) ? time : -1;
    }
}