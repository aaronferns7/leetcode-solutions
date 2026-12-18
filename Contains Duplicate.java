// 217. Contains Duplicate (Easy)
// https://leetcode.com/problems/contains-duplicate/
// Time: O(n), Space: O(n)
//
// Logic: walk through the array once, keeping a HashSet of every number seen
// so far. Before adding a number, check whether it is already in the set. If
// it is, that number has appeared before, so return true right away. If the
// loop finishes without a repeat, every number was distinct, so return false.

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            if(seen.contains(nums[i])){
                return true;
            }
            seen.add(nums[i]);
        }
        return false;
    }
}
