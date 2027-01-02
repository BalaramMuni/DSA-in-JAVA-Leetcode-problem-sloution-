class Solution {
    public boolean checkzero(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean checkqueries(int nums[], int queries[][], int m) {
        int diff[] = new int[nums.length]; //  this is the difference array it fills all 0 initially
        for (int k = 0; k < m; k++) {
            int start = queries[k][0];
            int end = queries[k][1]+1;
            
            diff[start] = diff[start] + queries[k][2];

            if(end < nums.length){
                diff[end] = diff[end] - queries[k][2];
            }
        }
            int cumSum = 0;

            for(int i=0;i<nums.length;i++){
                cumSum += diff[i];
                diff[i] = cumSum;

                if(nums[i] - diff[i] > 0){ // yahan pe nums[i] 0 nai bana abhi tak 
                    return false;
                }
            }
        
          return true;
    }

    public int minZeroArray(int[] nums, int[][] queries) {
        //normal brute force approach me hum ek ek quesries ko process karenge and check karenge it satisfied zero array or not it take more time so we need to apply binary search to convert the linear TC to log(n) TC
        // problem solved using prefix sum with binary search applying on queries 

        //first check the nums is already all zero or not
        if (checkzero(nums)) {
            return 0;
        }
        int l = 0;
        int r = queries.length;
        int ans = -1;
        while(l <= r){
            int mid = l+(r-l)/2;
            if (checkqueries(nums, queries, mid) == true) {
                ans = mid; 
                r= mid-1;
            }else{
                l = mid+1;
            }
        }
        return ans;
    }
}