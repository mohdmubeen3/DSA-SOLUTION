class Solution {
    public int minDeletion(String s, int k) {
        
        int n = s.length();

        int count = 0;

        int [] freq = new int[64];

        for(int i = 0; i<n; i++){

            if(freq[s.charAt(i) - 'a'] == 0){
                count++;
               
            }
            freq[s.charAt(i) - 'a']++;
        }

        int remove = count - k;

        if (remove <= 0) return 0;

        int[] cnt = new int[17];


        for (int f : freq) if (f > 0) cnt[f]++;

        int ans = 0;
        for (int f = 1; remove > 0; f++) {


            int take = Math.min(cnt[f], remove);

            ans += take * f;

            remove -= take;
        }


        return ans;
        
        
    }
}