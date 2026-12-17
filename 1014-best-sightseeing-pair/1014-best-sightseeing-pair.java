class Solution {
    public int maxScoreSightseeingPair(int[] values) {

        int max1 = values[0] + 0;
        int ans = Integer.MIN_VALUE;
        for(int j = 1; j < values.length; j++){
            int current2 = values[j] - j;
            ans = Math.max(ans, max1 + current2);
            int current1 = values[j] + j;
            max1 = Math.max(max1, current1);
        }

        return ans;
    }
}