
class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int count=0;
        for (int i=0; i<nums.length; i++) {
            for (int j=i+2; j<nums.length; j++) {
                int diff =nums[i+1]-nums[i];
                boolean isArithmetic =true;
                for (int k= i+1;k<= j;k++) {
                    if (nums[k]-nums[k-1]!=diff) {
                        isArithmetic = false;
                        break;
                    }
                }
                if (isArithmetic) {
                    count++;
                }
            }
        }

        return count;
    }
}
