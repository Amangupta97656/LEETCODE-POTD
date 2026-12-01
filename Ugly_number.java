class Solution {
    public int nthUglyNumber(int n, int a1, int b1, int c1) {
        long a = a1;
        long b = b1;
        long c = c1;

        long start = 1;
        long end = Math.min(a, Math.min(b, c)) * n;

        while (start < end) {
            long mid = start + (end - start) / 2;

            long count = getCount(mid, a, b, c);

            if (count >= n) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }

        return (int) start;
    }

    private long getCount(long mid, long a, long b, long c) {
        long ab = lcm(a, b, mid);
        long bc = lcm(b, c, mid);
        long ac = lcm(a, c, mid);
        long abc = lcm(ab, c, mid);

        return mid / a + mid / b + mid / c
                - mid / ab - mid / bc - mid / ac
                + mid / abc;
    }

    private long lcm(long a, long b, long limit) {
        long gcd = gcd(a, b);
        long value = a / gcd;

        if (value > limit / b) {
            return limit + 1;
        }

        return value * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}