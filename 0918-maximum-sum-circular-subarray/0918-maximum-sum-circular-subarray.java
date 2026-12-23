class Solution {
   public  boolean check(int arr[]){
        for(int i=0;i<arr.length;i++){
            if(arr[i] >=0){
                return false;
            }
        }
        return true;
   }
    public int maxSubarraySumCircular(int[] nums) {
        // here to find both normal kadanes and circular kadanes and find the maximum sum between them 
        //why 2 method some case normal kadanes gives max sum or some case circular so find both 

        //here we need to handle the extra edge case for all negative like [- 3 , -5 , -2]
        //in circulr method sum is 0 and in normal kadanes sum is -2 and the max is 0 which is not possible so we need to retun the normal kadanes val where all the -ve values are present in hole array not a single +ve element is not present 

        //normal kadanes
        int normal = nums[0];
        int total = nums[0];
        int min = nums[0];
        int result = nums[0];
        int minsum = nums[0];
        for (int i = 1; i<nums.length; i++) {
            normal = Math.max(normal + nums[i], nums[i]);
            min = Math.min(min + nums[i], nums[i]);
            minsum = Math.min(minsum, min); // it check overall min sum agar ek negative ke bad ek positive aa gaya toh wo neg value kam ho jayega but min sum wo neg value ko maintain karega

            //circular = total - min subaarya sum
            total = total + nums[i];
            result = Math.max(result, normal);
            
        }
        if(check(nums)){
            return result;
        }
        return Math.max(result , Math.max(normal , total-minsum));
    }
}