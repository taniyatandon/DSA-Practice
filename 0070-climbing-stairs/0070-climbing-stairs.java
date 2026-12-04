class Solution {
    public int climbStairs(int n) {
        int prev=1;
        int curr=1;
        for(int i=n-2;i>=0;i--){
            int temp=curr+prev;
            prev=curr;
            curr=temp;
        }
        return curr;
    }
}