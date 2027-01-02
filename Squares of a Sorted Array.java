// 977. Squares of a Sorted Array (Easy)
// https://leetcode.com/problems/squares-of-a-sorted-array/
// Time: O(n log n), Space: O(log n)   (sorting)
//
// Logic: square every element in place, then sort. The sort is needed because
// squaring a negative number makes it positive, which can break the order.

class Solution {
    public int[] sortedSquares(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        Arrays.sort(nums);
        return nums;
    }
}
