class Solution {
    public int coinChange(int[] coins, int amount) {
        // have a mem[i] - least no of coins needed to achieve target i
        // if amt is one target

        int[] dp = new int[amount+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for(int i=1; i<=amount; i++) {
            for(int c : coins) {
                if(i-c >=0 && dp[i - c] != Integer.MAX_VALUE){
                    dp[i] = Math.min(dp[i], dp[i - c] + 1);
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }
}
