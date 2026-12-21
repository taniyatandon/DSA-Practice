class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans= new ArrayList<>();
        char[] arr= s.toCharArray();
        solve(arr,0,new ArrayList<>(),ans);
        return ans;
    }
    private void solve(char[] arr, int index,List<String> list,List<List<String>> ans){
        if(index==arr.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        StringBuilder st=new StringBuilder();
        for(int i=index;i<arr.length;i++){
            st.append(arr[i]);
            String str = st.toString();
            String rev = new StringBuilder(str).reverse().toString();
            if(str.equals(rev)){
                list.add(str);
                solve(arr,i+1,list,ans);
                list.remove(list.size() - 1);
            }
          
        }
        
    }
}