class Solution {
    public int candyDistribution(int numAdults, int numChildren) {

        int adults = numAdults;
        int child = numChildren + 1;

        int time = 0;

        while(true){

            int childCandies = Math.min(8, child);
            
            int adultCandies = Math.min(4, adults);

            childCandies +=Math.min(4-adultCandies, child - childCandies);


            adultCandies += Math.min(8-Math.min(8, child), adults - adultCandies);

            if(childCandies == child){


                return time;
            }

            child -= childCandies;

            adults -= adultCandies;

            time += 5;
        }
    }
}