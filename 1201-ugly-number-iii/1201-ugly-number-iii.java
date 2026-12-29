class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long lo = 1;
        long hi = 2_000_000_000L;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;
            if (count >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
}