class Solution {
    public int climbStairs(int n) {
        if(n<=2)return n;
        int prev=1;
        int next=2;
        int i=0;
        while(i<n-2){
            int temp=prev+next;
            prev=next;
            next=temp;
            i++;
        }
        return next;
    }
}