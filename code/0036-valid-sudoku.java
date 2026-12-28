class Solution {
    public boolean isValidSudoku(char[][] board) {
        int N = 9;
        Set<Character> []row = new HashSet[N];
        Set<Character> []column = new HashSet[N];
        Set<Character> []box = new HashSet[N];

        for(int i=0; i<N; i++){
            row[i] = new HashSet<>();
            column[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }

        for(int r=0; r<N; r++){
            for(int c=0; c<N; c++){
                char value = board[r][c];

                if(value == '.')continue;
                if(row[r].contains(value)) return false;
                row[r].add(value);
                if(column[c].contains(value)) return false;
                column[c].add(value);
                int boxIndex = (r/3) * 3 + (c/3);
                if(box[boxIndex].contains(value)) return false;
                box[boxIndex].add(value);
            }
        }
        return true;
    }
}

/*
36. Valid Sudoku
https://leetcode.com/problems/valid-sudoku/

Difficulty : Medium
Topics     : Array, Hash Table, Matrix
Runtime    : 4 ms
Memory     : 45.9 MB

------------------------------------------------------------

Determine if a `9 x 9` Sudoku board is valid. Only the filled cells need to be validated according to the following rules:

  1. Each row must contain the digits `1-9` without repetition.
  2. Each column must contain the digits `1-9` without repetition.
  3. Each of the nine `3 x 3` sub-boxes of the grid must contain the digits `1-9` without repetition.

Note:

  * A Sudoku board (partially filled) could be valid but is not necessarily solvable.
  * Only the filled cells need to be validated according to the mentioned rules.

Example 1:

![](https://upload.wikimedia.org/wikipedia/commons/thumb/f/ff/Sudoku-by-L2G-20050714.svg/250px-Sudoku-by-L2G-20050714.svg.png)

    Input: board =
    [["5","3",".",".","7",".",".",".","."]
    ,["6",".",".","1","9","5",".",".","."]
    ,[".","9","8",".",".",".",".","6","."]
    ,["8",".",".",".","6",".",".",".","3"]
    ,["4",".",".","8",".","3",".",".","1"]
    ,["7",".",".",".","2",".",".",".","6"]
    ,[".","6",".",".",".",".","2","8","."]
    ,[".",".",".","4","1","9",".",".","5"]
    ,[".",".",".",".","8",".",".","7","9"]]
    Output: true

Example 2:

    Input: board =
    [["8","3",".",".","7",".",".",".","."]
    ,["6",".",".","1","9","5",".",".","."]
    ,[".","9","8",".",".",".",".","6","."]
    ,["8",".",".",".","6",".",".",".","3"]
    ,["4",".",".","8",".","3",".",".","1"]
    ,["7",".",".",".","2",".",".",".","6"]
    ,[".","6",".",".",".",".","2","8","."]
    ,[".",".",".","4","1","9",".",".","5"]
    ,[".",".",".",".","8",".",".","7","9"]]
    Output: false
    Explanation: Same as Example 1, except with the 5 in the top left corner being modified to 8. Since there are two 8's in the top left 3x3 sub-box, it is invalid.

Constraints:

  * `board.length == 9`
  * `board[i].length == 9`
  * `board[i][j]` is a digit `1-9` or `'.'`.
*/
