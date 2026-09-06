class Solution {
    public int singleNumber(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<nums.length; i++) {
            int count = 1;
            if(map.containsKey(nums[i])){
                count++;
                map.put(nums[i], count);
            } else {
                map.put(nums[i], count);
            }
        }

        for(Map.Entry<Integer, Integer> value : map.entrySet()) {
            if(value.getValue() == 1) return value.getKey();
        }
        return -1;
    }
}

/*
136. Single Number
https://leetcode.com/problems/single-number/

Difficulty : Easy
Topics     : Array, Bit Manipulation
Runtime    : 12 ms
Memory     : 45.4 MB

------------------------------------------------------------

Given a non-empty array of integers `nums`, every element appears twice except for one. Find that single one.

You must implement a solution with a linear runtime complexity and use only constant extra space.

Example 1:

Input: nums = [2,2,1]

Output: 1

Example 2:

Input: nums = [4,1,2,1,2]

Output: 4

Example 3:

Input: nums = [1]

Output: 1

Constraints:

  * `1 <= nums.length <= 3 * 104`
  * `-3 * 104 <= nums[i] <= 3 * 104`
  * Each element in the array appears twice except for one element which appears only once.

Hints:
  1. Think about the XOR (^) operator's property.
*/
