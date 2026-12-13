class Solution {
    public int waysToMakeFair(int[] nums) {
        int rightEven = 0, rightOdd = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                rightEven += nums[i];
            } else {
                rightOdd += nums[i];
            }
        }

        int leftEven = 0, leftOdd = 0;
        int ways = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                rightEven -= nums[i];
            } else {
                rightOdd -= nums[i];
            }
            int newEvenSum = leftEven + rightOdd;
            int newOddSum = leftOdd + rightEven;

            if (newEvenSum == newOddSum) {
                ways++;
            }
            if (i % 2 == 0) {
                leftEven += nums[i];
            } else {
                leftOdd += nums[i];
            }
        }

        return ways;
    }
}