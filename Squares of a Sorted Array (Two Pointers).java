// 977. Squares of a Sorted Array (Easy)
// https://leetcode.com/problems/squares-of-a-sorted-array/
// Time: O(n), Space: O(n)   (the answer array; O(1) extra besides it)
//
// Logic: the largest square is always at one of the two ends. Compare the
// squares at both ends, write the larger one at the back of a new array, and
// move that pointer inward. Repeat until the pointers cross.

class Solution {
    public int[] sortedSquares(int[] nums) {
        int ans[]= new int[nums.length];
        int left=0;
        int right=nums.length-1;
        int point=nums.length-1;
        while(left<=right){
            int l= nums[left]*nums[left];
            int r=nums[right]*nums[right];
            if(l>r){
                ans[point]=l;
                left++;
            }else{
                ans[point]=r;
                right--;
            }
            point--;
        }
        return ans;
    }
}
