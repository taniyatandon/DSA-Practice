class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        Queue<Integer> q= new LinkedList<>();
        int[] indegree=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            int u=prerequisites[i][0];
            int v=prerequisites[i][1];
            adj.get(v).add(u);
            indegree[u]++;
        }
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0)q.add(i);
        }
        
        int courses=0;
        while(!q.isEmpty()){
            int node=q.poll();
            courses++;
            for(int i : adj.get(node)){
                indegree[i]--;
                if(indegree[i]==0)q.add(i);
            }
        }
        if(courses==numCourses)return true;
        return false;
        
    }
}