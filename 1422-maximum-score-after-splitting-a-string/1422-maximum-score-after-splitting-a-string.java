class Solution {
    public int maxScore(String s) {
        int onecount = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '1'){
                onecount++;
            }
        }
        int max = 0;
        int zerocount = 0;
        for(int j=0;j<s.length()-1;j++){
            if(s.charAt(j) == '0'){
                zerocount++;
            }else{
                onecount--;
            }
            max = Math.max(max,zerocount+onecount);
        }
        return max;
    }
}