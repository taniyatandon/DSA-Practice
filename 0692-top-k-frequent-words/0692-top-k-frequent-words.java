class Solution {
    public List<String> topKFrequent(String[] words, int k) {
     Map<String,Integer> mp=new HashMap<>();
     for(String s:words){
        mp.put(s,mp.getOrDefault(s,0)+1);
     }
     PriorityQueue<String> pq=new PriorityQueue<>((a,b)->{
            if(mp.get(a)!=mp.get(b)){
                return Integer.compare(mp.get(b),mp.get(a));
            }
            return a.compareTo(b);
        });
    pq.addAll(mp.keySet());
     List<String> list=new ArrayList<>();
     while(!pq.isEmpty() && k>0){
        k--;
        list.add(pq.poll());
     }
     return list;
    }
}