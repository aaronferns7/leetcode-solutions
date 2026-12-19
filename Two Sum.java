// 1. Two Sum (Easy)
// https://leetcode.com/problems/two-sum/
// Time: O(n), Space: O(n)
//
// Logic: walk through the array once, keeping a HashMap from each number seen
// so far to its index. For the current number, work out the "complement" it
// needs (target - nums[i]). If that complement is already a key in the map,
// the pair is found: return the complement's stored index and the current
// index. Otherwise store the current number with its index and move on.

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map <Integer , Integer> map= new HashMap<> ();
        int okay;
        for(int i=0;i<nums.length;i++){
            okay = target - nums[i];
            if(map.containsKey(okay)){
                return new int[]{map.get(okay), i};
            }
            map.put(nums[i],i);

        }
        return new int[]{};
    }
}
