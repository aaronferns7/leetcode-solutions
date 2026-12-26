// 136. Single Number (Easy)
// https://leetcode.com/problems/single-number/
// Time: O(n log n), Space: O(log n) (used by the sort)
//
// Logic: sort the array so equal numbers sit next to each other, then check it
// two at a time. Before the single number, every pair (i, i + 1) matches. The
// first pair that doesn't match starts with the single number, so return
// nums[i]. If every pair matches, the single number is the last element.

class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        for (int i=0;i<nums.length-1;i=i+2){
            if(nums[i]!=nums[i+1]){
                return nums[i];
            }

        }
        return nums[nums.length - 1];
    }
}
