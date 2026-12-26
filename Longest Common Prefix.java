// 14. Longest Common Prefix (Easy)
// https://leetcode.com/problems/longest-common-prefix/
// Time: O(n * m), Space: O(1)   (n = number of strings, m = length of strs[0])
//
// Logic: use the first string as the reference and check one column at a time.
// For each index i, compare strs[0].charAt(i) with the character at i in every
// other string. If a string has already ended or its character is different,
// the common prefix is the part before i, so return strs[0].substring(0, i).
// If no column fails, the whole first string is the common prefix.

class Solution {
    public String longestCommonPrefix(String[] strs) {
        for(int i=0;i<strs[0].length();i++){
            for(int j=1;j<strs.length;j++){
                if (i == strs[j].length() || strs[j].charAt(i) != strs[0].charAt(i)) {
                    return strs[0].substring(0, i);
                }
            }
        }
        return strs[0];
    }
}
