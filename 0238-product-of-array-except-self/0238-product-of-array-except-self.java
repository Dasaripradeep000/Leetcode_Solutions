class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] num = new int[n];
        int p = 1;

        // Left products
        for(int i = 0; i < n; i++){
            num[i] = p;
            p = p * nums[i];
        }

        // Right products
        p = 1;

        for(int i = n - 1; i >= 0; i--){
            num[i] = num[i] * p;
            p = p * nums[i];
        }

        return num;
    }
}
