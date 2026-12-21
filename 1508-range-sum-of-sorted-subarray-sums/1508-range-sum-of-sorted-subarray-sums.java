class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        final int MOD = 1_000_000_007;
        int[] sums = new int[n * (n + 1) / 2];
        int idx = 0;

        for (int i = 0; i < n; i++) {
            int curr = 0;
            for (int j = i; j < n; j++) {
                curr += nums[j];
                sums[idx++] = curr;
            }
        }

        Arrays.sort(sums);

        long ans = 0;
        for (int i = left - 1; i < right; i++) {
            ans = (ans + sums[i]) % MOD;
        }
        return (int) ans;
    }
}