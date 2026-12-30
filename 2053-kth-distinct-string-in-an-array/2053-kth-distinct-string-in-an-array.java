class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm = new HashMap<>();
        ArrayList<String> li = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (hm.containsKey(arr[i])) {
                hm.put(arr[i], hm.get(arr[i]) + 1);
            } else {
                hm.put(arr[i], 1);
            }
        }
        
        int count = 0;
        String ans = "";
      for(int j = 0;j<arr.length;j++){
        if(hm.get(arr[j]) == 1){
            ans = arr[j];
            count++;
        }
        if(count == k){
            return ans;
        }

      }
      return "";
    }
}