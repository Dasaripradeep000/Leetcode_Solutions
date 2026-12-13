class Solution {
    public boolean canAliceWin(int[] nums) {
        int single=0;
        int two=0;
        int total=0;
        for(int i=0; i<nums.length; i++){
            total += nums[i];
            if(nums[i] >=0 && nums[i] <=9){
                single += nums[i];

            }
            if(nums[i]>=10 && nums[i]<100){
                two += nums[i];
            }

        }
        if (single > (total - single) || two > (total - two)) {
            return true;
        }
        return false;
        
        
    }
}