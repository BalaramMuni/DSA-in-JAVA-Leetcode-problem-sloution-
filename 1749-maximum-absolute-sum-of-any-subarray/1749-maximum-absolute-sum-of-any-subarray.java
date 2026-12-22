class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxsum = nums[0];
        int minsum = nums[0];
        int result =Math.abs(nums[0]);
        for(int i=1;i<nums.length;i++){
            //maxsum calculate karna hai and min sum kyun calculate karna hai -> kyun ki yahan pe abs karne ko bola gaya hai 
            maxsum = Math.max(maxsum + nums[i] , nums[i]);

            minsum = Math.min(minsum + nums[i] , nums[i]);

            result = Math.max(result , Math.max(Math.abs(maxsum),Math.abs(minsum)));

        }
        return result;
    }
}