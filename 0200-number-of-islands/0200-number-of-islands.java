class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int islands=0;
        int[] delrows=new int[]{1,0,-1,0};
        int[] delcols=new int[]{0,-1,0,1};
        boolean[][] visited=new boolean[n][m];
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    q.add(new int[]{i,j});
                    visited[i][j]=true;
                    islands++;
                    while(!q.isEmpty()){
                        int[] node=q.poll();
                        int r=node[0];
                        int c=node[1];
                        for(int k=0;k<4;k++){
                            int row=r+delrows[k];
                            int col=c+delcols[k];
                            if(row>=0 && row<n && col>=0 && col<m && !visited[row][col] && grid[row][col]=='1'){
                                q.add(new int[]{row,col});
                                visited[row][col]=true;
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }
}