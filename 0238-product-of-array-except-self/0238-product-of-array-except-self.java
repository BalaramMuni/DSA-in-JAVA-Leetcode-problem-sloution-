class Solution {
    public int[] productExceptSelf(int[] nums) {
        //prefix array
        int prefix[] = new int[nums.length];
        int suffix[] = new int[nums.length];
        
        //make prefix array
        prefix[0] = 1;
        for(int i=1;i<nums.length;i++){
            prefix[i] = prefix[i-1]*nums[i-1];
        }
        //make suffix
        suffix[nums.length-1] = 1;
        for(int j=nums.length-2;j>=0;j--){
            suffix[j] = suffix[j+1]*nums[j+1];
        }
        // multiply both array and store into ans array
        int ans[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i] = prefix[i] * suffix[i];
        }
        return ans;
    }
}