// 290. Word Pattern (Easy)
// https://leetcode.com/problems/word-pattern/
// Time: O(n + m), Space: O(m) (n = pattern length, m = length of s)
//
// Logic: split s into words; there must be exactly one word per pattern
// character. Walk both together, keeping a HashMap from each character to its
// word and a HashSet of the words already taken. If the character is already
// in the map, its word must be the same as before. If it is new, the word must
// not be taken by another character; otherwise store the new pair. Any broken
// rule returns false.

class Solution {
    public boolean wordPattern(String pattern, String s) {
        String words[] = s.split(" ");
        if(pattern.length() != words.length){
            return false;
        }
        HashMap<Character, String> charToWord = new HashMap<>();
        HashSet<String> seenWords = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if (charToWord.containsKey(c)) {
                if (!charToWord.get(c).equals(w)) {
                    return false;}
            } else {
                if (seenWords.contains(w)) {
                    return false;}
                charToWord.put(c, w);
                seenWords.add(w);}}
        return true;
    }
}
