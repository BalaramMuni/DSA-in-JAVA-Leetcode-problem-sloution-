class Solution {
    public String replaceDigits(String s) {
     //convert string into charr array 
     char arr[] = s.toCharArray();
    //change the odd idx and replace into previous inx ka value + curr idx ka number 
     for(int i=1;i<arr.length;i=i+2){
        //convert charnum int int num
        int x = arr[i]-'0';
        char result = (char)(arr[i-1]+x);
        arr[i] = result;
        }
    String ans = new String(arr);
    return ans;

    }
}