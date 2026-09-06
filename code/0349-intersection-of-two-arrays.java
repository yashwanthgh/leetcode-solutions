class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for(int n : nums1){
            set.add(n);
        }
        Set<Integer> intersection = new HashSet<>();
        for(int n : nums2) {
            if(set.contains(n)){
                intersection.add(n);
            }
        }

        int[] newArray = new int[intersection.size()];
        int i = 0;
        for(int n : intersection){
            newArray[i++] = n;
        }
        return newArray;
    }
}

/*
349. Intersection of Two Arrays
https://leetcode.com/problems/intersection-of-two-arrays/

Difficulty : Easy
Topics     : Array, Hash Table, Two Pointers, Binary Search, Sorting
Runtime    : 2 ms
Memory     : 43.7 MB

------------------------------------------------------------

Given two integer arrays `nums1` and `nums2`, return an array of their intersection. Each element in the result must be unique and you may return the result in any order.

Example 1:

    Input: nums1 = [1,2,2,1], nums2 = [2,2]
    Output: [2]

Example 2:

    Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
    Output: [9,4]
    Explanation: [4,9] is also accepted.

Constraints:

  * `1 <= nums1.length, nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 1000`
*/
