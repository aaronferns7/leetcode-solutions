// 26. Remove Duplicates from Sorted Array (Easy)
// https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Time: O(n), Space: O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        int i=1;
        if(nums.length ==0 ){
            return 0;
        }
        for(int j=1;j<nums.length;j++){
            if(nums[j]!=nums[i-1]){
                nums[i]=nums[j];
                i++;
            }
        }
        return i;

    }
}
