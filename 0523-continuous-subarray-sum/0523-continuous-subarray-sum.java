class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        //here the key point is 1st we have to find the prefix array 
        //and loop me hume reminder nikal ke hashmap me store karna hai agar reminder map me pehle se present hoga toh 
        //hume multiple of k miljayega //ex - [23 , 2 , 4 , 6 , 7] ---> [23 , 25 , 29 , 35 , 42] and k=6
        // both 23 and 29 ka reminder 5 and usme se pata chalta hai ki agar 29 se 23 minus hoga toh multiple of 6 ayega 

        //make prefix array
        int prefix[] = new int[nums.length];
        HashMap<Integer,Integer> hm = new HashMap<>();
        prefix[0] = nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i] = prefix[i-1] + nums[i];
        }
        for(int j=0;j<prefix.length;j++){
            //for single element in prefix array by using condition i>0 kyun ki 0 idx me element single hoga jo ki avoid karna hai acc to question 
            if(prefix[j] % k == 0 && j>0){
                return true;
            }

            int rem = prefix[j] % k;
            if(!hm.containsKey(rem)){
                hm.put(rem,j);
            }
            if(hm.containsKey(rem) && j-hm.get(rem) >=2){
                return true;
            }
            
        }
        return false;
    }
}