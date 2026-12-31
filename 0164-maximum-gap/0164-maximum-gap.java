import java.util.*;
class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        if(nums.length == 1){
            return 0;
        }
        int max=0; 
        for(int i=1; i<nums.length; i++){
            int current = (i==0)? nums[0] : nums[i] - nums[i-1];
            if(current > max){
                max = current;
            }
        }
        return max;
    }
}