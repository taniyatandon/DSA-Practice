class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indegree=new int[numCourses];
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int u=prerequisites[i][0];
            int v=prerequisites[i][1];
            adj.get(v).add(u);
            indegree[u]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0)q.add(i);
        }
        int[] ans=new int[numCourses];
        int idx=0;
        while(!q.isEmpty()){
            int node=q.poll();
            ans[idx++]=node;
            for(int i:adj.get(node)){
                indegree[i]--;
                if(indegree[i]==0)q.add(i);
            }
        }
        if(idx != numCourses) return new int[0];
        return ans;
    }
}