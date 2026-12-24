class Solution {
    private void dfs(int i,int j,char[][] grid,boolean[][] visited){
        int n=grid.length;
        int m=grid[0].length;
        if(i<0 || i>=n || j<0 || j>=m)return;
        if(grid[i][j]=='0'|| visited[i][j])return;
        visited[i][j]=true;
        dfs(i+1,j,grid,visited);
        dfs(i,j-1,grid,visited);
        dfs(i-1,j,grid,visited);
        dfs(i,j+1,grid,visited);
    }
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int n=grid.length;
        int m=grid[0].length;
        int islands=0;
        boolean[][] visited=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    islands++;
                    dfs(i,j,grid,visited);
                }
            }
        }
        return islands;
    }
}