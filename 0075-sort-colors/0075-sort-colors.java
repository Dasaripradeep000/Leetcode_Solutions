class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;

        for (int i=0; i<n-1; i++){
            int minpos =i;
            for (int j=i+1; j<n; j++){
                if (nums[minpos]>nums[j]){
                    minpos=j;
                }
            }
            int temp = nums[minpos];
            nums[minpos] = nums[i];
            nums[i] = temp;

        }
 
    }
}
