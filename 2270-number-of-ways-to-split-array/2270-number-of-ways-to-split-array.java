class Solution {
    public int waysToSplitArray(int[] nums) {
        //     int n = nums.length;
        //     int total = 0;
        //     for(int k=0; k<n ;k++){
        //         total+=nums[k];             //count total
        //     }
        //     int curr = 0;
        //     int count=0;
        //    for(int i=0;i<n-1;i++){
        //         curr = curr + nums[i];
        //         total = total - nums[i];

        //         if(curr >= total){
        //             count++;
        //         }
        //    }
        //    return count;
        int count = 0;
        int n = nums.length;
        long prefix[] = new long[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i-1] + nums[i];
        }
        for(int j=0;j<n-1;j++){
            long val = prefix[n-1] - prefix[j];
            if(prefix[j] >= val){
                count++;
            }
        }

        return count;
    }
}