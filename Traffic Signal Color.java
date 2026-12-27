// 3894. Traffic Signal Color (Easy)
// https://leetcode.com/problems/traffic-signal-color/
// Time: O(1), Space: O(1)
//
// Logic: check the timer against each rule in order with an if / else-if chain
// and return the matching color. If no rule matches, return "Invalid".

class Solution {
    public String trafficSignal(int timer) {
        if( timer == 0){
            return "Green";
        }else if (timer == 30){
            return "Orange";
        }else if( timer >30 && timer<=90){
            return "Red";
        }else{
            return "Invalid";
        }
    }
}
