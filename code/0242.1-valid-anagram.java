class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> map = new HashMap<Character, Integer>();
        for(char c: s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for(char c: t.toCharArray()){
            if(map.containsKey(c)){
                map.put(c, map.getOrDefault(c, 0) - 1);
                if(map.get(c) == 0) map.remove(c);
            } else {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
        }
        if(map.isEmpty()) return true;
        return false;
    }
}

/*
242. Valid Anagram
https://leetcode.com/problems/valid-anagram/

Difficulty : Easy
Topics     : Hash Table, String, Sorting
Runtime    : 17 ms
Memory     : 46.2 MB

------------------------------------------------------------

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

Example 1:

Input: s = "anagram", t = "nagaram"

Output: true

Example 2:

Input: s = "rat", t = "car"

Output: false

Constraints:

  * `1 <= s.length, t.length <= 5 * 10^4`
  * `s` and `t` consist of lowercase English letters.

Follow up: What if the inputs contain Unicode characters? How would you adapt your solution to such a case?
*/
