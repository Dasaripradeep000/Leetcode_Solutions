public class Solution {
    public boolean uniformArray(int[] nums1) {
        int n = nums1.length;
        int minOdd = Integer.MAX_VALUE;
        int minOddIdx = -1;

        for (int i = 0; i < n; i++) {
            if (nums1[i] % 2 != 0 && nums1[i] < minOdd) {
                minOdd = nums1[i];
                minOddIdx = i;
            }
        }

        // If no odd numbers exist, nums1 is already all even
        if (minOddIdx == -1) return true;

        int[] nums2 = new int[n];
        for (int i = 0; i < n; i++) {
            if (nums1[i] % 2 != 0) {
                nums2[i] = nums1[i];
            } else if (nums1[i] > minOdd) {
                nums2[i] = nums1[i] - minOdd;
            } else {
                return false;
            }
        }

        return true;
    }
}
