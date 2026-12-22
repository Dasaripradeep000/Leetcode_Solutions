class Solution {
    public int findMirrorException(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int rev = reverse(nums[i]);
            boolean found = false;

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == rev) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return nums[i];
            }
        }
        return -1;
    }

    public int reverse(int a) {
        int reverse = 0;
        while (a > 0) {
            int last = a % 10;
            reverse = reverse * 10 + last;
            a = a / 10;
        }
        return reverse;
    }
}
