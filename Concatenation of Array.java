// 1929. Concatenation of Array (Easy)
// https://leetcode.com/problems/concatenation-of-array/
// Time: O(n), Space: O(n)

class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[nums.length * 2];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = nums[i % nums.length];
        }
        return ans;
    }
}
