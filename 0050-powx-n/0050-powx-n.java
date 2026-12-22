class Solution {
    public double myPow(double x, int n) {
        long N = n; // Cast to long to avoid overflow when n = Integer.MIN_VALUE (-2147483648)
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }

        double result = 1.0;
        double a = x;

        while (N > 0) {
            if ((N % 2) == 1) {
                result *= a;
            }
            a*= a;
            N /= 2;
        }

        return result;
    }
}
