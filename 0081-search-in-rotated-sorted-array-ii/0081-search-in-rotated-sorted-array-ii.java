class Solution {
    public boolean search(int[] nums, int target) {
        int i=0;
        int end=nums.length-1;
        while(i<=end){
            int mid=i+(end-i)/2;
            if(nums[mid]==target)return true;
            if(nums[i] !=target && nums[i]==nums[end]){
                i++;
                end--;
            }
            else if(nums[mid]>=nums[i]){
                if(nums[mid]>target && nums[i]<=target){
                    end=mid-1;
                }else{
                    i=mid+1;
                }
            }else{
                if(nums[mid]<target && nums[end]>=target){
                    i=mid+1;
                }else{
                    end=mid-1;
                }
            }
        }
        return false;
    }
}