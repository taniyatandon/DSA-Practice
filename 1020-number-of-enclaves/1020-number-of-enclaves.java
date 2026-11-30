class Solution {
    public int numEnclaves(int[][] grid) {
        Queue<int[]> q=new LinkedList<>();
        int[] delrows=new int[]{-1,0,1,0};
        int[] delcols=new int[]{0,1,0,-1};
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] visited=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 || i==n-1 || j==0 || j==m-1){
                    if(grid[i][j]==1){
                        q.add(new int[]{i,j});
                        visited[i][j]=true;
                    }
                }
            }
        }
        while(!q.isEmpty()){
            int[] node=q.poll();
            int row=node[0];
            int col=node[1];
            for(int i=0;i<4;i++){
                int nrow=row+delrows[i];
                int ncol=col+delcols[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && !visited[nrow][ncol] && grid[nrow][ncol]==1){
                    q.add(new int[]{nrow,ncol});
                    visited[nrow][ncol]=true;
                }
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]==1){
                    ans++;
                }
            }
        }
        return ans;
    }
}