/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        Node root=new Node(node.val);
        Map<Node,Node> mp=new HashMap<>();
        Queue<Node> q=new LinkedList<>();
        q.add(node);
        mp.put(node,root);
        while(!q.isEmpty()){
            Node curr=q.poll();
            for(Node neigh:curr.neighbors){
                if(!mp.containsKey(neigh)){
                    mp.put(neigh,new Node(neigh.val));
                    q.add(neigh);
                }
                mp.get(curr).neighbors.add(mp.get(neigh));
            }
        }
        return root;
    }
}