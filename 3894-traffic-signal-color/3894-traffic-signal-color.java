class Solution {
    public String trafficSignal(int timer) {
        String green = "Green";
        String orange = "Orange";
        String red = "Red";
        String invalid = "Invalid";
        if(timer == 0){
            return green;
        }
         if(timer == 30){
            return orange;
        }
        if(timer > 30 && timer <= 90){
             return red;
        }
    return invalid;
    }
}