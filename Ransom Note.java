// 383. Ransom Note (Easy)
// https://leetcode.com/problems/ransom-note/
// Time: O(m + n), Space: O(1) for the 26 counters (m = magazine length, n = ransomNote length)
//
// Logic: a note longer than the magazine can never be built, so return false
// straight away. Otherwise count every letter in the magazine (the stock),
// then use up one letter for each character of the note. If a letter is
// needed when its count is already 0, the magazine has run out: return false.

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if(ransomNote.length()>magazine.length()){
            return false;
        }
        int [] alphabet_c=new int[26];

        for(char c: magazine.toCharArray()){
            alphabet_c[c-'a']++;
        }
        for(char c: ransomNote.toCharArray()){
            if(alphabet_c[c-'a']==0){
                return false;
            }
            alphabet_c[c-'a']--;
        }
        return true;
    }
}
