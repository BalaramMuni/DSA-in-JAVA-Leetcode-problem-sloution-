class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>(); // why tree set becuz tree set automatically remove duplicate and store the values in ascending order
        for (int i = 0; i < s.length(); i++) {
            int val = s.charAt(i) - '0';
            if (val >= 0 && val <= 9) {
                set.add(val);
            }
        }
        if (set.size() < 2) {
            return -1;
        }
        int high = set.last(); // to get biggest value
        int second = set.lower(high); // to get 2nd largest value
        return second;
    }
}