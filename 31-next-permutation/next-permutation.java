class Solution {
    public void reverse(int[] nums, int left, int right){
    while(left < right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;

        left++;
        right--;
    }
}
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        int i  = n - 2;
        int pivot = -1;

        while(i >= 0){

            if(nums[i] < nums[i+1]){
                pivot = i ;
                break;

            }

            i--;
        }
        if(pivot == -1){
             reverse(nums, 0, n-1);
                return;
            }

        int succ = Integer.MAX_VALUE;
        int idx = 0;

        for(int j = pivot + 1; j<n; j++){
            if(nums[j] > nums[pivot] && nums[j] <= succ){
                succ = nums[j];
                idx = j;      
            }

        }

        int temp = nums[pivot];
        nums[pivot] = nums[idx];
        nums[idx] = temp;

        reverse(nums, pivot + 1, n - 1);
    }
}