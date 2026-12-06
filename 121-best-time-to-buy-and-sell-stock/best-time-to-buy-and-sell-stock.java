class Solution {
    public int maxProfit(int[] prices) {

        int maxPro = 0;
        
        int min = Integer.MAX_VALUE;
        
        for(int num : prices){
            if(min > num){
                min = num;
            }

            maxPro = Math.max(maxPro, num - min);
        }


        return maxPro;
    }
}