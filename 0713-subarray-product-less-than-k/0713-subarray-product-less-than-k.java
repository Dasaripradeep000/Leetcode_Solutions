class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count =0;
        for(int i =0; i<nums.length; i++) {
            long product=1;
            for(int j =i; j<nums.length; j++) {
                if(product>=k || product >(k - 1)/ nums[j]) {
                    break;
                }
                product = product * nums[j];

                if(product < k) {
                    count++;
                }
            }
        }

        return count;
    }
}
