import java.util.*;
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int e1 = 0;
        int e2 = 0;
        int c1  =0;
        int n = nums.length;
        int c2 = 0;

        for(int num : nums){

            if(e1 == num){
                c1++;
            } else if(e2 == num){
                c2++;
            } else if(c1 == 0){
                e1 = num;
                c1 = 1;
            } else if(c2 ==0){
                e2 = num;
                c2 = 1;
            } else {
                c1--;
                c2--;
            }
        }

        ArrayList<Integer> list  = new ArrayList<>();
        c1 =0;
        c2 = 0;

        for(int num : nums){
            if(e1 == num) c1++;
            else if(e2 == num) c2++;
        }

        if(c1 > n/3 ) list.add(e1);
        if(c2 > n/3) list.add(e2);


        return list;


    }
}