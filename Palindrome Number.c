// 9. Palindrome Number (Easy)
// https://leetcode.com/problems/palindrome-number/
// Time: O(log n), Space: O(1)

bool isPalindrome(int x) {
    long long reverse=0;
    int temp= x;
    if(x<0){
        return false;
    }
    while(temp!=0){
        reverse=(reverse*10)+(temp%10);
        temp=temp/10;
    }
    return reverse==x;
   
}

