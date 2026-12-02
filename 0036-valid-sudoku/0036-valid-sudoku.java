class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<String> rowSet = new HashSet<>();
        HashSet<String> colSet = new HashSet<>();
        HashSet<String> boxSet = new HashSet<>();

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {

                char num = board[i][j];

                if(num == '.') {
                    continue;
                }

                String row = i + "" + num;
                String col = j + "" + num;
                String box = (i / 3) + "" + (j / 3) + "" + num;

                if(!rowSet.add(row)) {
                    return false;
                }

                if(!colSet.add(col)) {
                    return false;
                }

                if(!boxSet.add(box)) {
                    return false;
                }
            }
        }

        return true;
    }
}