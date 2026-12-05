import java.util.*;
class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for(Character ch : s.toCharArray()){

            if(!st.isEmpty()){
                if(Math.abs(st.peek() - ch) == 1 || Math.abs(st.peek()- ch) == 25){
                    st.pop();
                    continue;
                }


            }

            st.push(ch);
        }

        String str = st.stream().map(String::valueOf).collect(Collectors.joining(""));


        return str;
    }
}