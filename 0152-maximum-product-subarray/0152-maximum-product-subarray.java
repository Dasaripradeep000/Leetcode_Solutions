
class Solution {
    public int maxProduct(int[] nums) {

        int max = nums[0];
        int maxEnd = nums[0];
        int minEnd = nums[0];

        for(int i = 1; i < nums.length; i++) {

            int num = nums[i];

            if(num < 0) {
                int temp = maxEnd;
                maxEnd = minEnd;
                minEnd = temp;
            }

            maxEnd = Math.max(num, maxEnd * num);
            minEnd = Math.min(num, minEnd * num);

            max = Math.max(max, maxEnd);
        }

        return max;
    }
}
