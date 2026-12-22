class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        
        int[] remainderCount = new int[k];
        remainderCount[0] = 1;
        
        int prefixMod = 0;
        int totalSubarrays = 0;
        
        for (int num : nums) {
            prefixMod = (prefixMod + num % k + k) % k;
      
            totalSubarrays += remainderCount[prefixMod];
            remainderCount[prefixMod]++;
        }
        
        return totalSubarrays;
    }
}
