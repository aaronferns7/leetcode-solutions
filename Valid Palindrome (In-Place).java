// 125. Valid Palindrome (Easy)
// https://leetcode.com/problems/valid-palindrome/
// Time: O(n), Space: O(1)
//
// Logic: put one pointer at each end of the original string. If a pointer is on
// something that is not a letter or digit, move only that pointer. Otherwise
// compare the two characters in lowercase. Any mismatch means false. If the
// pointers meet or cross, it is a palindrome.

class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        while(left<right){
            char a=s.charAt(left);
            char b=s.charAt(right);
            if(!Character.isLetterOrDigit(a)){
                left++;
            }else if(!Character.isLetterOrDigit(b)){
                right--;
            }else{
                if(Character.toLowerCase(a)!=Character.toLowerCase(b)){
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}
