// 387. First Unique Character in a String (Easy)
// https://leetcode.com/problems/first-unique-character-in-a-string/
// Time: O(n), Space: O(1)
//
// Logic: count first, then look. The first pass counts how many times each
// letter appears, using one array of 26 counters. The second pass walks the
// string again in its original order, and the first letter whose count is 1 is
// the answer. If no letter has a count of 1, return -1.

class Solution {
    public int firstUniqChar(String s) {
        int alphabet_c[] = new int[26];
        for(int i=0;i<s.length();i++){
            char c= s.charAt(i);
            alphabet_c[c-'a']++;
        }
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(alphabet_c[c-'a']==1){
                return i;
            }
        }
        return -1;

    }
}
