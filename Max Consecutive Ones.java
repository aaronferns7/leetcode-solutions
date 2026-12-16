// 485. Max Consecutive Ones (Easy)
// https://leetcode.com/problems/max-consecutive-ones/
// Time: O(n), Space: O(1)

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0;
        int newcount=0;
        for(int i = 0; i<nums.length;i++){
            if(nums[i]==1){
                newcount++;
                if(max<newcount){
                    max=newcount;
                }
            }else{
                if(max<newcount){
                    max=newcount;
                }
                newcount =0;
            }
        }
        return max;
    }
}
