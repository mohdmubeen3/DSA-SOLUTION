class Solution {
    public long maxProduct(int[] nums) {

        long a = 0; 
        long b = 0; 

        for (int num : nums) {

            long absVal = Math.abs((long) num);

            if (absVal > a) {

                b = a;
                a = absVal;

            } else if (absVal > b) {

                b = absVal;
                
            }
        }

        return a * b * 100_000L;
    }
}