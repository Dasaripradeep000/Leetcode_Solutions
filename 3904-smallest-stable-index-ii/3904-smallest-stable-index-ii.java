class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] before = new int[n];
        int [] after = new int[n];
        before[0] = nums[0];
        for(int i=1; i<n; i++){
            before[i] = Math.max(before[i-1],nums[i]);
        }
        after[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            after[i] = Math.min(after[i+1],nums[i]);
        }
        for(int i=0; i<n; i++){
            if(before[i]-after[i]<=k){
                return i;
            }
        }
        return -1;
        
    }
}
