import java.util.*;
class Solution {
    public int countSubarrays(int[] nums) {

        int n = nums.length;

        HashSet<Integer> st = new HashSet<>();

        for(int i = 0; i<n; i++){
            st.add(nums[i]);
        }


        return nums.length - st.size();
    }
}