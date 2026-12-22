// 189. Rotate Array (Medium)
// https://leetcode.com/problems/rotate-array/
// Time: O(n), Space: O(n)

class Solution {
    public void rotate(int[] nums, int k) {
       int n=nums.length;
       int result[]=new int[n];
       int left = nums[0];
       int index=0;
       k=k%n;
       int start = n-k;
       for(int right=start;right<nums.length;right++){
            result[index++]=nums[right];
       }
       for(left=0;left<start;left++){
            result[index++]=nums[left];
       }
       for(int i=0;i<nums.length;i++){
            nums[i]=result[i];
       }
    }
}
