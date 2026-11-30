class Solution {
    public boolean isBipartite(int[][] graph) {
        boolean[] visited=new boolean[graph.length];
        boolean[] color=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                visited[i]=true;
                color[i]=true;
                Queue<Integer> q=new LinkedList<>();
                q.add(i);
                while(!q.isEmpty()){
                    int node=q.poll();
                    boolean col=color[node];
                    for(int j:graph[node]){
                        if(!visited[j]){
                            color[j]=!col;
                            q.add(j);
                            visited[j]=true;
                        }else{
                            if(visited[j] && color[j]==col)return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}