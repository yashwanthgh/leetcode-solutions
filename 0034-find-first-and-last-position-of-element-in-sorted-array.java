class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int index = binarySearch(nums, target);
        if (index == -1) return new int[]{-1, -1};
        return findRange(nums, index);
    }

    private int binarySearch(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int middle = start + (end - start)/ 2;
            if (nums[middle] > target) end = middle - 1;
            else if (nums[middle] < target) start = middle + 1;
            else return middle;
        }
        return - 1;
    }

    private int[] findRange(int[] nums, int index) {
        int left = index;
        int right = index;

        while (left > 0 && nums[left - 1] == nums[index]) {
            left--;
        }
        while (right < nums.length - 1 && nums[right + 1] == nums[index]) {
            right++;
        }

        return new int[]{left, right};
    }
}

/*
34. Find First and Last Position of Element in Sorted Array
https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

Difficulty : Medium
Topics     : Array, Binary Search
Runtime    : 0 ms
Memory     : 46.2 MB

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

  * `0 <= nums.length <= 105`
  * `-109 <= nums[i] <= 109`
  * `nums` is a non-decreasing array.
  * `-109 <= target <= 109`
*/
