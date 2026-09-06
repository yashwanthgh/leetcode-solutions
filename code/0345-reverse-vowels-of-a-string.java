class Solution {
    public String reverseVowels(String s) {
        String vowels = "aeiouAEIOU";
        int left  = 0;
        int right = s.length() - 1;
        char[] chars = s.toCharArray();

        while (left < right) {
            while (left < right && vowels.indexOf(chars[left]) == -1) {
                left++;
            }
            while (left < right && vowels.indexOf(chars[right]) == -1) {
                right--;
            }
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }
}

/*
345. Reverse Vowels of a String
https://leetcode.com/problems/reverse-vowels-of-a-string/

Difficulty : Easy
Topics     : Two Pointers, String
Runtime    : 3 ms
Memory     : 45.5 MB

------------------------------------------------------------

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in both lower and upper cases, more than once.

Example 1:

Input: s = "IceCreAm"

Output: "AceCreIm"

Explanation:

The vowels in `s` are `['I', 'e', 'e', 'A']`. On reversing the vowels, s becomes `"AceCreIm"`.

Example 2:

Input: s = "leetcode"

Output: "leotcede"

Constraints:

  * `1 <= s.length <= 3 * 105`
  * `s` consist of printable ASCII characters.
*/
