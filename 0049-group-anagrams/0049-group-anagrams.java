class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp= new HashMap<>();
        for(String s:strs){
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            if(mp.containsKey(new String(arr))){
                mp.get(new String(arr)).add(s);
            }else{
                List<String> list = new ArrayList<>();
                list.add(s);
                mp.put(new String(arr),list);
            }
        }
        return new ArrayList<>(mp.values());
    }
}