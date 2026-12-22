class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int ans = 1;
        for (int i = 0; i < n; i++) {
            dp[i] = 1; 
            for (int j = 0; j < i; j++) {
                if (isPrime(i - j)) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int k = 2; k * k <= x; k++) {
            if (x % k == 0) {
                return false;
            }
        }
        return true;
    }
}
