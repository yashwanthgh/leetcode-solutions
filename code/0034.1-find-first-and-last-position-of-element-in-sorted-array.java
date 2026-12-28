class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        return new int[]{binarySearch(nums, target, true), binarySearch(nums, target, false)};
    }
    public int binarySearch(int[] array, int target, boolean isFirst){
        int answer = -1;
        int left = 0;
        int right = array.length-1;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(array[mid] == target){
                answer = mid;
                if(isFirst) right = mid - 1;
                else left = mid + 1;
            }
            else if(array[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return answer;
    }
}

/*
34. Find First and Last Position of Element in Sorted Array
https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

Difficulty : Medium
Topics     : Array, Binary Search
Runtime    : 0 ms
Memory     : 48 MB

------------------------------------------------------------

Given an array of integers `nums` sorted in non-decreasing order, find the starting and ending position of a given `target` value.

If `target` is not found in the array, return `[-1, -1]`.

You must write an algorithm with `O(log n)` runtime complexity.

Example 1:

    Input: nums = [5,7,7,8,8,10], target = 8
    Output: [3,4]

Example 2:

    Input: nums = [5,7,7,8,8,10], target = 6
    Output: [-1,-1]

Example 3:

    Input: nums = [], target = 0
    Output: [-1,-1]

Constraints:

  * `0 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * `nums` is a non-decreasing array.
  * `-10^9 <= target <= 10^9`
*/
