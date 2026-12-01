class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
      
        long bc = lcm(b, c);


        long ac = lcm(a, c);


          long abc = lcm(ab, c);

        long low = 1;


        long high = 2_000_000_000L;


        while (low < high) {
            long mid = low + (high - low) / 2;


            long count = countUgly(mid, a, b, c, ab, bc, ac, abc);

            if (count >= n) {
                high = mid;
            } else {


                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long bc, long ac, long abc) {


        return (x / a) + (x / b) + (x / c)
                 - (x / ab) - (x / bc) - (x / ac)
             + (x / abc);
    }

    private long gcd(long x, long y) {


        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }


        return x;
    }

    private long lcm(long x, long y) {
        
        return (x / gcd(x, y)) * y;
    }
}