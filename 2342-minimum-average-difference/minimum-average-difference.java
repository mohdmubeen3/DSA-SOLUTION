class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;


        long min = Long.MAX_VALUE;

        long  ans = 0;


        for(int i = 0; i<n; i++){
            total += nums[i];

        }

        long curr = 0;

        for(int i = 0; i<n; i++){

            curr += nums[i];

            long left = (curr )/ (i + 1);

            long rem = n - i - 1;

            long right = 0;

            if(rem > 0){
                right = (total - curr)/(rem);
            } else {
                 right = 0;
            }

            long diff = Math.abs(left - right);


            if(min > diff){
                min = diff;
                ans = i;
            }
     
        }

        return (int) ans;
      
    }
}