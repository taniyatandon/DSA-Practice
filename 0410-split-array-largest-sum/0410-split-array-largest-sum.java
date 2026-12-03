class Solution {
    public int splitArray(int[] nums, int k) {
        int low=nums[0];
        int high=nums[0];
        for(int i=1;i<nums.length;i++){
            low=Math.max(nums[i],low);
            high+=nums[i];
        }
        int sum=high;
        while(low<=high){
           int mid = low + (high - low) / 2;
            if(calculate(mid,nums)<=k){
                sum=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return sum;
    }
    private int calculate(int high,int[] nums){
        int pages=1;
        int sum=0;
        for(int i:nums){
            if(sum+i<=high){
                sum+=i;
            }else{
                pages++;
                sum=i;
            }
        }
        return pages;
    }
}