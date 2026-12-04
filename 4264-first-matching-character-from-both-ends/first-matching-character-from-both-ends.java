class Solution {
    public int firstMatchingIndex(String s) {
        int l = 0;

        int n = s.length();

        int r = n-1;

        while(l <= r){
            if(s.charAt(l) == s.charAt(r)){
                return l;
            } else {
                l++;
                r--;
            }
        }

        return -1;
    }
}