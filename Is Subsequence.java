// 392. Is Subsequence (Easy)
// https://leetcode.com/problems/is-subsequence/
// Time: O(n), Space: O(1)   (n = length of t)
//
// Logic: two pointers, i on s and j on t. j moves every step; i moves only
// when the characters match. If i reaches the end of s, every character of s
// was found in order, so s is a subsequence of t.

class Solution {
    public boolean isSubsequence(String s, String t) {
        int i=0;
        int j=0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}
