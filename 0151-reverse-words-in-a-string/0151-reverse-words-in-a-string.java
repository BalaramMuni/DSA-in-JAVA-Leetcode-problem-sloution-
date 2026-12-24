class Solution {
    public String reverseWords(String s) {
        String str = s.trim().replaceAll("\\s+", " ");
        //now job is remove unnecessary string from a string and maintain a single space
        
        String arr[] = str.split(" ");
        //now my arr is  = [' ' , ' ' ,...like that ]

        ArrayList<String> li = new ArrayList<>();
        int k=0;
        for(int i=arr.length-1;i>=0;i--){
            li.add(arr[i]);
            if(i != 0){
                li.add(" ");
            }
            k++;
        }
        String result = String.join("",li);
        return result;
    }
}