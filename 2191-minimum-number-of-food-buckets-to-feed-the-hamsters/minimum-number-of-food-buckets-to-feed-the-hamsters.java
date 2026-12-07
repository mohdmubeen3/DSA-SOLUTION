class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        int last = -2;

        for (int i = 0; i < n; i++) {

            if (hamsters.charAt(i) == 'H') {

                if (last == i - 1) continue;

                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    last = i + 1;
                    ans++;
                }
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    last = i - 1;
                    ans++;
                }
                else {
                    return -1;
                }
            }
        }

        return ans;
    }
}