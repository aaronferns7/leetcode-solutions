// 347. Top K Frequent Elements (Medium)
// https://leetcode.com/problems/top-k-frequent-elements/
// Time: O(n + d log d), Space: O(d) (n = length of nums, d = distinct numbers)
//
// Logic: count every number in a HashMap, put the distinct numbers in a list,
// and sort that list by count from highest to lowest. The first k numbers in
// the list are the answer.

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for( int i=0;i<nums.length;i++){
            int bllnr= nums[i];
            if(!map.containsKey(bllnr)){
                map.put(bllnr,1);
            }else{
                map.put(bllnr,map.get(bllnr)+1);
            }
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        list.sort((x, y) -> map.get(y) - map.get(x));
        int[] result = new int[k];
        for (int i = 0; i < result.length; i++) {
            result[i] = list.get(i);
        }
        return result;
    }
}
