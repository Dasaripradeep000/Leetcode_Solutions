class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] freq = new int[2*10001];
        for(int i=0; i<nums.length; i++){
            freq[nums[i]+10000]++;
        }
        int[] ans= new int[k];
        for(int i=0; i<k ;i++){
            ans[i] = max(freq);
           
        }
        return ans;
        

    }
    public static int max(int[] freq){
        int max =Integer.MIN_VALUE;
        int idx=0;
        for(int i=0; i<freq.length ;i++){
            int current=freq[i];
            if(current > max){
                max = current;
                idx=i;
            }
        }
        freq[idx]=0;
        return idx-10000;
    }
}