class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int prefix = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 1){
                prefix = prefix+1;
            }else{
                prefix = prefix-1;
            }
            if(prefix == 0 && i>0){
                max = Math.max(max,i+1);
            }
            if(!hm.containsKey(prefix)){
                hm.put(prefix,i);
            }else{
                int val = i - hm.get(prefix);
                max = Math.max(max,val);
            }
        }
        if(max == Integer.MIN_VALUE){
            return 0;
        }
        return max;
    }
}