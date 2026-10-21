class Solution {
    public int climbStairs(int n) {
        if(n<=1) return n;
        int f1 = 0;
        int f2 = 1;
        for(int i=1;i<=n;i++)
        {
            int temp = f1+f2;
            f1 = f2;
            f2 = temp;
        }
        return f2;
    }
}