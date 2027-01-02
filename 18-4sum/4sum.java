import java.util.*;
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        ArrayList<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        Arrays.sort(nums);


        for(int i = 0; i<n-2; i++){
            int ele = nums[i];

              if(i > 0 && nums[i] == nums[i-1]) continue;

            for(int j = i + 1; j<n-1; j++){

              if(j > i + 1 && nums[j] == nums[j-1]) continue;

                int ele2 = nums[j];

                int l = j + 1;
                int r = n-1;

                

                while(l<r){

                    long sum = (long) ele + ele2 + nums[l] + nums[r];

                    if(sum == target){
                        ans.add(Arrays.asList(ele , ele2, nums[l], nums[r]));

                        while(l<r && nums[l] == nums[l+1]) l++;
                        while(l < r && nums[r] == nums[r-1]) r--;


                        l++;
                        r--;


                    } else if(sum > target){
                        r--;

                    } else {
                        l++;
                    }
                }

            }
        }

        return ans;
    }
}