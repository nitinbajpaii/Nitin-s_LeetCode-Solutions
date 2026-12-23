class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        long[] dp = new long[amount+1];
        dp[0]=1;
        for(int a: coins){
            for(int i=a;i<=amount;i++){
                dp[i] += dp[i-a];
            }
        }
        return (int)dp[amount];
    }
}