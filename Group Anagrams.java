// 49. Group Anagrams (Medium)
// https://leetcode.com/problems/group-anagrams/
// Time: O(n * k log k), Space: O(n * k) (n = number of words, k = longest word)
//
// Logic: anagrams become the same string once their letters are sorted, so
// use the sorted word as a HashMap key. For each word, sort its letters to get
// the key, create an empty list if the key is new, and add the original word
// to that list. The values of the map are the groups.

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String word=strs[i];
            char letters[] = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
