class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                char curr = board[i][j];

                if (curr == '.') {
                    continue;
                }

                String row = curr + " in row " + i;
                String col = curr + " in col " + j;
                String box = curr + " in box " + (i / 3) + "-" + (j / 3);

                if (set.contains(row) ||
                    set.contains(col) ||
                    set.contains(box)) {

                    return false;
                }

                set.add(row);
                set.add(col);
                set.add(box);
            }
        }

        return true;
    }
}
