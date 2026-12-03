class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Array of HashSet banao
        HashSet<Character>[] row = new HashSet[9];
        HashSet<Character>[] col = new HashSet[9];
        HashSet<Character>[] boxes = new HashSet[9];

        // HashSet ko initialize kro!
        for (int i = 0; i < 9; i++) {
            row[i] = new HashSet<>();
            col[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        // Traverse kro
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];

                // Check kro
                if (val == '.') {
                    continue;
                }

                int boxIdx = (r / 3) * 3 + (c / 3);

                if (row[r].contains(val) || col[c].contains(val)
                    || boxes[boxIdx].contains(val)) {
                    return false;
                }

                row[r].add(val);
                col[c].add(val);
                boxes[boxIdx].add(val);
            }
        }
        // return kro
        return true;
    }
}
