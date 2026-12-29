class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisites
        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0)
                    continue;

                // Prerequisites not completed
                if ((mask & pre[i]) != pre[i])
                    continue;

                int nextMask = mask | (1 << i);

                dp[nextMask] = Math.max(
                    dp[nextMask],
                    dp[mask] + score[i] * pos
                );
            }
        }

        return dp[total - 1];
    }
}