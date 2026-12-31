class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int arr[] = new int[n+1];
        int result[] = new int[n];
        //stores the values by using line sweeping 
        for(int i=0;i<bookings.length;i++){
            int first = bookings[i][0]-1; // why -1 becuz array starts from 0 but fligh number starts from 1 so wee nedd to -1
            int last = bookings[i][1];
            arr[first] = arr[first] + bookings[i][2];
            arr[last] = arr[last] + (-bookings[i][2]);
        }
        //after line sweeping apply ing prefix sum to get the original array
        //initially
        result[0] = arr[0];
        for(int j=1;j<result.length;j++){
            result[j] = result[j-1] + arr[j];
        }
        return result;
    }
}