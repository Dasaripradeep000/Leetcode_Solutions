class Solution {
    public long countValidSubstrings(String s) {

        long ans = 0;

        int lastA = -1;
        int lastAB = -1;
        int lastABC = -1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == 'a') {
                lastA = i;
            }
            else if (ch == 'b' && lastA != -1) {
                lastAB = lastA;
            }
            else if (ch == 'c' && lastAB != -1) {
                lastABC = lastAB;
            }

            ans += i - lastABC;
        }

        return ans;
    }
}
