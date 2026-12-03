class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int[] leftsum = new int[n];
        int[] rightsum = new int[n];

        int count = 0;
        for (int i = 0; i < n; i++) {
            leftsum[i] = count;
            count += nums[i];
        }

        int count2 = 0;
        for (int i = n - 1; i >= 0; i--) {
            rightsum[i] = count2;
            count2 += nums[i];
        }

        for (int i = 0; i < n; i++) {
            ans[i] = Math.abs(leftsum[i] - rightsum[i]);
        }

        return ans;
    }
}