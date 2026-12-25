// 387. First Unique Character in a String (Easy)
// https://leetcode.com/problems/first-unique-character-in-a-string/
// Time: O(n^2), Space: O(1)
//
// Logic: take each character in turn and compare it with every other position
// in the string. If the same letter turns up anywhere else, it is not unique,
// so stop early and try the next one. The first character that survives the
// whole scan is the answer. If none survives, return -1.

class Solution {
    public int firstUniqChar(String s) {
        for(int i=0; i<s.length(); i++){
            Boolean unique=true;
            for(int j=0; j<s.length(); j++){
                if(i!=j && s.charAt(i)==s.charAt(j)){
                    unique=false;
                    break;
                }

            }
            if(unique==true){
                return i;
            }
        }
        return -1;
    }
}
