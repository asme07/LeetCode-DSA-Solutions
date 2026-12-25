class Solution {
    int[] dp;
    int maxChoosableInteger;
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        int sum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (desiredTotal <= 0) return true;
        if (sum < desiredTotal) return false;
        this.maxChoosableInteger = maxChoosableInteger;
        dp = new int[1 << maxChoosableInteger];
        return dfs(0, desiredTotal);
    }
    private boolean dfs(int mask, int remaining) {
        if (dp[mask] != 0) {
            return dp[mask] == 1;
        }
        for (int i = 1; i <= maxChoosableInteger; i++) {
            int bit = 1 << (i - 1);
            if ((mask & bit) == 0) {
                if (i >= remaining ||
                    !dfs(mask | bit, remaining - i)) {
                    dp[mask] = 1;
                    return true;
                }
            }
        }
        dp[mask] = -1;
        return false;
    }
}