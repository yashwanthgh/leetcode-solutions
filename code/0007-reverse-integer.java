class Solution {
    public int reverse(int x) {
        int n = x;
        if(x > Integer.MAX_VALUE) return 0;
        if(x < Integer.MIN_VALUE) return 0;
        if(x == 0) return 0;
        if(x < 0) x *= -1;
        int reversed = 0;
        while(x > 0){
            int mod = x%10;
            if(reversed > Integer.MAX_VALUE/10) return 0;
            reversed = reversed * 10 + mod;
            x /= 10;
        }
        if(n < 0) reversed *= -1;
        return reversed;
    }
}

/*
7. Reverse Integer
https://leetcode.com/problems/reverse-integer/

Difficulty : Medium
Topics     : Math
Runtime    : 2 ms
Memory     : 41.8 MB

------------------------------------------------------------

Given a signed 32-bit integer `x`, return `x` with its digits reversed. If reversing `x` causes the value to go outside the signed 32-bit integer range `[-2^31, 2^31 - 1]`, then return `0`.

Assume the environment does not allow you to store 64-bit integers (signed or unsigned).

Example 1:

    Input: x = 123
    Output: 321

Example 2:

    Input: x = -123
    Output: -321

Example 3:

    Input: x = 120
    Output: 21

Constraints:

  * `-2^31 <= x <= 2^31 - 1`
*/
