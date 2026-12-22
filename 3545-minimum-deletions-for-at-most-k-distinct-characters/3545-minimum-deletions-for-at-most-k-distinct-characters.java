class Solution {
    public int minDeletion(String s, int k) {
        ArrayList<Integer> li = new ArrayList<>();
        //steps to solve 
        //1. jitna letter hoga sare ka freq nikalna hai 
        //2. then sare number ko li me add karke sort karna hai agar li ka sie less or equal hua k ke sath toh achha hai return 0 karna 
        //3. agar k se bada hoga toh kitna bada hoga utna smallest number lena hai or usko mila ke return karna hai

        int freq[] = new int[123];
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int j = 0; j < freq.length; j++) {
            li.add(freq[j]);
        }

      Collections.sort(li);

        if (li.size() <= k) {
            return 0;
        } else {
            int num = li.size() - k;
            int m = 0;

            while (num != 0) {
                sum = sum + li.get(m);
                num--;
                m++;
            }
        }
        return sum;
    }
}