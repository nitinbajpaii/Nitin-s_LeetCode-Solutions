class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int cntFresh=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[] {i,j,0});
                }
                else if(grid[i][j]==1){
                    cntFresh++;
                }
            }
        }
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        int time=0;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];
            int t = curr[2];
            time= Math.max(time,t);

            for(int i=0;i<4;i++){
                int nrow = row + delRow[i];
                int ncol = col + delCol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && grid[nrow][ncol]==1){
                    q.add(new int[]{nrow,ncol,t+1});
                    grid[nrow][ncol]=2;
                    cntFresh--;
                }
            }
        }
        if(cntFresh !=0){
            return -1;
        }
        return time;
    }
}