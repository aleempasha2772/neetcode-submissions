class Solution {
    public int climbStairs(int n) {
        if(n == 1) return 1;
        if(n == 2) return 2;

        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        dp[n] = find(dp, n);
        return dp[n];
    }

    private int find(int dp[], int n) {
        if(n == 1) return 1;
        if(n == 2) return 2;

        if(dp[n] != -1) {
            return dp[n];
        }
        dp[n] = find(dp, n-1) + find(dp, n-2);

        return dp[n];
    }
}
