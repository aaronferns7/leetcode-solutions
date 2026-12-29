// 125. Valid Palindrome (Easy)
// https://leetcode.com/problems/valid-palindrome/
// Time: O(n), Space: O(n)
//
// Logic: convert the string to lowercase and remove everything that is not a
// letter or digit. Then put one pointer at each end and compare, moving inward.
// Any mismatch means false. If the pointers meet or cross, it is a palindrome.

class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        s=s.replaceAll("[^a-z0-9]","");
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
