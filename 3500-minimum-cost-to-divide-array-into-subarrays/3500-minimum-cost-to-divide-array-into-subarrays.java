class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        // Base case
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            // Contribution of starting a new partition
            long extra = (long) k *
                         (prefixCost[n] - prefixCost[i]);

            // Try every possible ending index
            for (int j = i; j < n; j++) {

                long sumCost = prefixCost[j + 1]
                             - prefixCost[i];

                long currentCost = prefixNums[j + 1]
                                 * sumCost + extra;

                dp[i] = Math.min(
                    dp[i],
                    currentCost + dp[j + 1]
                );
            }
        }

        return dp[0];
    }
}