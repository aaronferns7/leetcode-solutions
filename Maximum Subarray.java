// 53. Maximum Subarray (Medium)
// https://leetcode.com/problems/maximum-subarray/
// Time: O(n), Space: O(1)

class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum=nums[0];
        int currentsum=0;
        for(int i=0;i<nums.length;i++){
            currentsum=Math.max(nums[i],currentsum+nums[i]);
            maxsum = Math.max(maxsum, currentsum);
        }
        return maxsum;
    }
}
