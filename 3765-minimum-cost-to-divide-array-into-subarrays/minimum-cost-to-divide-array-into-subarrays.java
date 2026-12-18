class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        long totalCost = prefCost[n];

        for (int r = 1; r <= n; r++) {
            dp[r] = Long.MAX_VALUE;
            for (int l = 0; l < r; l++) {
                long subarrayCost = prefNum[r] * (prefCost[r] - prefCost[l])
                                  + (long) k * (totalCost - prefCost[l]);
                dp[r] = Math.min(dp[r], dp[l] + subarrayCost);
            }
        }

        return dp[n];
    }
}