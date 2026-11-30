class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q=new LinkedList<>();
        int[] delrows=new int[]{-1,0,1,0};
        int[] delcols=new int[]{0,1,0,-1};
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j,0});
                }
            }
        }
        int maxTime=0;
        int n=grid.length;
        int m=grid[0].length;
        while(!q.isEmpty()){
            int[] node=q.poll();
            int row=node[0];
            int col=node[1];
            int time=node[2];
            maxTime=Math.max(time,maxTime);
            for(int i=0;i<4;i++){
                int nrow = row + delrows[i];
                int ncol = col + delcols[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && grid[nrow][ncol]==1){
                    grid[nrow][ncol]=2;
                    q.add(new int[]{nrow,ncol,time+1});
                }
            }
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }
        return maxTime;
    }
}