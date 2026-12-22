class Solution {
    public int[] sortedSquares(int[] nums) {
        int ans[] = new int [nums.length];
        for(int i=0; i<nums.length;i++){
            ans[i] = nums[i] * nums[i];
        }
        for(int i=0; i<ans.length;i++){
            for(int j=0; j<ans.length-1;j++){
                if(ans[j] > ans[j+1]){
                    int temp = ans[j];
                    ans[j] = ans[j+1];
                    ans[j+1] = temp;
                }
            }
        }
        return ans;
    }
}
