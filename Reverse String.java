// 344. Reverse String (Easy)
// https://leetcode.com/problems/reverse-string/
// Time: O(n), Space: O(1)
//
// Logic: put one pointer at each end of the array. Swap the two characters,
// then move both pointers one step inward. Stop when they meet or cross.

class Solution {
    public void reverseString(char[] s) {
        int left=0;
        int right=s.length-1;
        while(left<right){
            char temp;
            temp=s[left];
            s[left]=s[right];
            s[right]=temp;
            left++;
            right--;
        }

    }
}
