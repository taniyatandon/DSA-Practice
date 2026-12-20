class Node{
    int key;
    int val;
    Node next;
    Node prev;
    Node(int key,int val){
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    Node head;
    Node tail;
    int capacity;
    Map<Integer,Node> mp=new HashMap<>();
    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(mp.containsKey(key)){
            Node node=mp.get(key);
            delete(node);
            add(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(mp.containsKey(key)){
            Node node=mp.get(key);
            delete(node);
            node.val=value;
            add(node);
        }
        else{
            if(mp.size()==capacity){
                Node del=tail.prev;
                delete(del);
                mp.remove(del.key);
            }
            Node newNode=new Node(key,value);
            mp.put(key,newNode);
            add(newNode);
        }
    }
    private void delete(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    private void add(Node node){
        node.next=head.next;
        head.next.prev=node;
        head.next=node;
        node.prev=head;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */