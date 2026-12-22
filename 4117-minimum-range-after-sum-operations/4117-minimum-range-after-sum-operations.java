class Solution {
    public int minRange(int a, int b, int c) {
        int optrange = Math.max(a, Math.max(b, c)) - Math.min(a, Math.min(b, c));
        
        int a1 = b + c;
        int max1 = Math.max(a1, Math.max(b, c));
        int min1 = Math.min(a1, Math.min(b, c));
        optrange = Math.min(optrange, max1 - min1);
        
        int b2 = a + c;
        int max2 = Math.max(a, Math.max(b2, c));
        int min2 = Math.min(a, Math.min(b2, c));
        optrange = Math.min(optrange, max2 - min2);
        
        int c3 = a + b;
        int max3 = Math.max(a, Math.max(b, c3));
        int min3 = Math.min(a, Math.min(b, c3));
        optrange = Math.min(optrange, max3 - min3);
        
        return optrange;
    }
}
