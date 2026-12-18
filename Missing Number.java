// 268. Missing Number (Easy)
// https://leetcode.com/problems/missing-number/
// Time: O(n), Space: O(1)
//
// Logic: nums holds n distinct numbers from 0..n, so exactly one is missing.
// The sum of 0..n is n*(n+1)/2. Subtract the actual sum of the array from
// that expected sum, and what is left is the missing number.

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expected = n * (n + 1) / 2;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        int output = expected - sum;
        return output;
    }
}
