// 205. Isomorphic Strings (Easy)
// https://leetcode.com/problems/isomorphic-strings/
// Time: O(n), Space: O(1)
//
// Logic: walk both strings together, keeping a HashMap from each character of
// s to the character of t that replaces it. If the character of s is already
// in the map, it must map to the same character of t as before. If it is new,
// the character of t must not be taken by another character of s; otherwise
// store the new pair. Any broken rule returns false.

class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> map = new HashMap<>();
        for( int i=0; i<s.length(); i++){
            char a= s.charAt(i);
            char b= t.charAt(i);

            if(map.containsKey(a)){
                if(map.get(a)!=b){
                    return false;
                }
            }else{
                if(map.containsValue(b)){
                    return false;
                }else{
                    map.put(a,b);
                }
            }
        }
        return true;
    }
}
