class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {

        int n = events.length;


        long prefix[][] = new long[n+1][3];
        for(int i = 0; i<n; i++){
            for(int s = 0; s<3; s++){
                prefix[i+1][s] = prefix[i][s] + events[i][s];
            }
        }

        long[][] dp = new long[n][3];
        for(int i = 0; i<n; i++){

            for(int s = 0; s<3; s++){
                dp[i][s] = Long.MIN_VALUE;

                for(int t = 0; t <= i; t++){

                    int len = i - t;

                    long points = prefix[i+1][s] - prefix[t][s];

                    long penalty = (long) decay[s] * len * (len + 1)/2;

                    long curr = points - penalty;

                    if(t == 0){
                        dp[i][s] = Math.max(dp[i][s], curr);
                    } else {

                        for(int p =0; p<3; p++){

                            if(p == s){
                                continue;
                            }

                            long val = dp[t-1][p] - transitionCost[p][s] + curr;

                            dp[i][s] = Math.max(dp[i][s], val);
                        }
                    }
                }
            }
        }

        long ans = Long.MIN_VALUE;

        for(int s = 0; s<3; s++){
            ans = Math.max(ans, dp[n-1][s]);
        }

        return ans;
    }
}