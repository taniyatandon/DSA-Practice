class Solution {
    public int findMin(int[] nums) {
        int i=0;
        int end=nums.length-1;
        int ans=Integer.MAX_VALUE;
        while(i<end){
            if(nums[i]>nums[end]){
                i++;
            }else if(nums[i]<nums[end]){
                end--;
            }else{
                ans=nums[i];
                i++;
                end--;
            }
        }
        return nums[i];
    }
}