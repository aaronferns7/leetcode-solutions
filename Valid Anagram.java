// 242. Valid Anagram (Easy)
// https://leetcode.com/problems/valid-anagram/
// Time: O(n), Space: O(1)
//
// Logic: two strings of different lengths can never be anagrams, so return
// false straight away. Otherwise use one array of 26 counters, one per letter.
// Every letter of s adds 1 and every letter of t subtracts 1. If the strings
// use the same letters the same number of times, everything cancels to 0.

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int count[]=new int [26];
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }
        for(int i=0;i<count.length;i++){
            if(count[i]!=0){
                return false;
            }
        }
        return true;
    }
}
