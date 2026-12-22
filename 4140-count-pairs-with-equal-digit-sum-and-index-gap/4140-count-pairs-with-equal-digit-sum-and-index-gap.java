class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int[] digitSum = new int[n];

        for (int i = 0; i < n; i++) {
            int val = nums[i];
            int sum = 0;
            while (val > 0) {
                sum += val % 10;
                val /= 10;
            }
            digitSum[i] = sum;
        }
        long[] freq = new long[100];
        long count = 0;
        int left = 0;

        for (int j = 0; j < n; j++) {
            while (j - left >= d) {
                freq[digitSum[left]]++;
                left++;
            }
            count += freq[digitSum[j]];
        }

        return count;
    }
}
