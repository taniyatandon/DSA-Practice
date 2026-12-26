class Solution {
    public boolean canJump(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return solve(nums, 0, dp);
    }

    private boolean solve(int[] nums, int i, int[] dp) {
        if(i == nums.length - 1) return true;
        if(i >= nums.length) return false;

        if(dp[i] != -1) return dp[i] == 1;

        for(int j = i + 1; j <= Math.min(nums.length - 1, i + nums[i]); j++) {
            if(solve(nums, j, dp)) {
                dp[i] = 1;
                return true;
            }
        }

        dp[i] = 0;
        return false;
    }
}