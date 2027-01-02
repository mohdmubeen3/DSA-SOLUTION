class Solution {
    public int secondHighest(String s) {
        
        int f = -1;
        int S = -1;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){

                int d = ch - '0';

                if(f < d){
                    S = f;
                    f = d;
                } else if(d > S && (int) d != f){
                    S = d;
                }
            }
        }

        return S;
    }
}