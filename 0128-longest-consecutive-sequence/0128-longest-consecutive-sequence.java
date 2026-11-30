class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int ans=0;
        for(int i:set){
            if(set.contains(i-1))continue;
            int next=i+1;
            int count=1;
            while(set.contains(next)){
                count++;
                next++;
            }
            ans=Math.max(count,ans);
        }
        return ans;
    }
}