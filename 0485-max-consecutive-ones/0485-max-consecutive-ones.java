class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int count = 0 , maxi = 0;

        for(int i = 0; i<n ;i++){
            if(nums[i] == 1){
                count++;
                // if(maxi <= count){
                //     maxi = count;
                // }
                maxi = Math.max(maxi ,count);
            }else if(nums[i] == 0){
                count = 0;
            }
        }
        return maxi;
    }
}