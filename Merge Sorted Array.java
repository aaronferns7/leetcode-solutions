// 88. Merge Sorted Array (Easy)
// https://leetcode.com/problems/merge-sorted-array/
// Time: O(m + n), Space: O(1)
//
// Logic: fill nums1 from the back. Compare the last unused element of each
// array and write the larger one at position k. Stop when nums2 is used up;
// whatever is left in nums1 is already in its place.

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1;
        int j=n-1;
        int k=nums1.length-1;
        while(j>=0){
            if(i>=0 && nums1[i] > nums2[j]){
                nums1[k]=nums1[i];
                i--;
            }else{
                nums1[k]=nums2[j];
                j--;
            }
            k--;
        }
    }
}
