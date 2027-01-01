class Solution {
    public boolean check(int arr[] , int arr1[]){
        for(int i=0;i<arr.length;i++){
            if(arr[i]<arr1[i]){
                return false;
            }
        }
        return true;
    }
    public boolean isZeroArray(int[] nums, int[][] queries) {
        //make a difference array of size n+1
        int diff[] = new int[nums.length+1];
        //quries ko iterate karenge and har idx ka start and end nikalke start idx me +1 rakhenge and end+1 idxme -1 rakhenge and 
        //uss diff array ka prefix sum nikalenge agar uss aray num se greater or equal hua toh return true nai toh return false

        for(int i=0;i<queries.length;i++){
            int start = queries[i][0];
            int end = queries[i][1]+1;

            diff[start] = diff[start]+1;
            diff[end] = diff[end]-1;
        }
        //applying prefix sum
        int prefix[] = new int[nums.length];
        prefix[0] = diff[0];
        for(int j=1;j<prefix.length;j++){
            prefix[j] = prefix[j-1] + diff[j];
        }
        //after completing the prefix array check wheather the prefix array is equals or greater or not 
        // above i have create one function to check the condition
        if(check(prefix,nums)){
            return true;
        } 
        return false;
    }
}