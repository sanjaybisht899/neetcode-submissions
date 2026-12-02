class Solution {
    public int minPathSum(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        boolean vistited[][] = new boolean[row][col];
        Integer dp[][] = new Integer[row][col];
        return helper(0,0,row,col,grid,vistited,dp);
    }
    public int helper(int x, int y, int row, int col,int[][] grid, boolean [][]visited,Integer [][]dp) {
        if(x == row-1 && y==col-1){
            // reach return current;
            return grid[x][y];
        }
        if(dp[x][y]!=null){
            return dp[x][y];
        }
        int result = Integer.MAX_VALUE;
        int dx[] = {0,1};
        int dy[] = {1,0};
        for(int i=0;i<2;i++){
            int tempx = x + dx[i];
            int tempy = y + dy[i];
            if(tempx>= 0 && tempx<row && tempy>= 0 && tempy<col && !visited[tempx][tempy]){
                result = Math.min(result,helper(tempx,tempy,row,col,grid,visited,dp));
            }
        }
        return dp[x][y] = grid[x][y] + result;
    }
}