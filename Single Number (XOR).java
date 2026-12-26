// 136. Single Number (Easy)
// https://leetcode.com/problems/single-number/
// Time: O(n), Space: O(1)
//
// Logic: XOR every number into result, starting from 0. A number XORed with
// itself is 0, and a number XORed with 0 is unchanged. Order doesn't matter,
// so the two copies of each number cancel wherever they are in the array, and
// only the single number is left.

class Solution {
    public int singleNumber(int[] nums) {
        int result=0;
        for ( int i=0; i<nums.length;i++){
            result=result^nums[i];
        }
        return result;
    }
}
