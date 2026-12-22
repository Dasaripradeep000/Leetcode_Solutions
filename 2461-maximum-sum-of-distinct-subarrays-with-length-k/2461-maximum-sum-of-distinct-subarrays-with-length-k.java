class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int max = 100000;
        long sum = 0;
        long sum1 = 0;
        long y = 0;
        long x = 0;
        int[] freq = new int[max + 1];

        for (int i = 0; i < nums.length; i++) {
            int a = nums[i];
            freq[a]++;
            if (freq[a] == 2) {
                x++;
            }
            sum1 += a;

            if (i >= k) {
                int b = nums[i - k];
                if (freq[b] == 2) {
                    x--;
                }
                freq[b]--;     
                sum1 -= b;
            }

            if (i >= k - 1 && x == 0) { 
                y = sum1;
                if (y > sum) {
                    sum = y;
                }
            }
        }
        return sum; 
    }
}