class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int prefix = 0;
        int count = 0;
        //initially
        hm.put(0,1);
        for(int i=0;i<nums.length;i++){
            prefix = prefix+nums[i];
            
            // int rem = ((prefix % k) + k) % k; // normal mode hanle only +ve number not negative so to convert +ve we take this formula 
            int rem = prefix % k;
            if(rem < 0){
                rem = rem +k;
            }
            if(hm.containsKey(rem)){
                count = count + hm.get(rem);
            }
            hm.put(rem,hm.getOrDefault(rem,0)+1);
        }
        return count;
    }
}