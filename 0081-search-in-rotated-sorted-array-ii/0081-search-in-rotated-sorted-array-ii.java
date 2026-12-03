class Solution {
    public boolean search(int[] nums, int target) {
        Set<Integer> st=new HashSet<>();
        for(int i:nums){
            st.add(i);
        }
        return st.contains(target);
    }
}