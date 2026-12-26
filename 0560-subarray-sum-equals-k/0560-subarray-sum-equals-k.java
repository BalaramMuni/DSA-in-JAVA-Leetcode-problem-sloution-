class Solution {
    public int subarraySum(int[] nums, int k) {
       HashMap<Integer , Integer> hm = new HashMap<>();
       //initially hashmap me 0 aya toh 1 addhoga count me 
       hm.put(0,1);

       int prefix = 0;
       int count =0;
       for(int i=0;i<nums.length;i++){
            prefix = prefix + nums[i];
            int val = prefix - k;
            if(hm.containsKey(val)){
                count = count + hm.get(val);
            }
            hm.put(prefix, hm.getOrDefault(prefix, 0) + 1);
       }
       return count;
    }
}