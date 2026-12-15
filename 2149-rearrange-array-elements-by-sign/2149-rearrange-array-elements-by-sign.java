class Solution {
    public int[] rearrangeArray(int[] nums) {
        int i=0;
        int j=1;
        int k=0;
        int[] ans=new int[nums.length];
        while(i<nums.length){
            if(nums[i]<0){
                ans[j]=nums[i];
                j+=2;
            }else{
                ans[k]=nums[i];
                k+=2;
            }
            i++;
        }
        return ans;
    }
}