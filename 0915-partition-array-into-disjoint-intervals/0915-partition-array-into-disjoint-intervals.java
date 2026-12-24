public class Solution {
    public int partitionDisjoint(int[] A) {
        int leftMax = A[0];
        int overallMax = A[0];
        int partitionIdx = 0;
        for (int i = 1; i < A.length; i++) {
            overallMax = Math.max(overallMax, A[i]);

            if (A[i] < leftMax) {
                partitionIdx = i;
                leftMax = overallMax;
            }
        }
        return partitionIdx + 1;
    }
}