// 451. Sort Characters By Frequency (Medium)
// https://leetcode.com/problems/sort-characters-by-frequency/
// Time: O(n + k log k), Space: O(n) (n = length of s, k = distinct characters)
//
// Logic: count every character in a HashMap, put the distinct characters in a
// list, and sort that list by count from highest to lowest. Then go through the
// list and append each character as many times as it was counted.

class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for ( int i=0; i<s.length(); i++){
            char c= s.charAt(i);
            if(!map.containsKey(c)){
                map.put(c,1);
            }else{
                map.put(c,map.get(c)+1);
            }
        }
        List<Character> list= new ArrayList<>(map.keySet());
        list.sort((x, y) -> map.get(y) - map.get(x));
        StringBuilder sb = new StringBuilder();
        for (char c : list) {
            for (int i = 0; i < map.get(c); i++) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
