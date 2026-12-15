class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int[] freq = new int[2001];

        for(int i = 0; i < arr.length; i++){
            freq[arr[i] + 1000]++;
        }
        int[] ans = new int[arr.length + 1];

        for(int i = 0; i < freq.length; i++){
            if(freq[i] > 0){
                ans[freq[i]]++;
            }
        }
        for(int i = 0; i < ans.length; i++){
            if(ans[i] > 1){
                return false;
            }
        }
        return true;
    }
}