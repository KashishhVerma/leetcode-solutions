class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean row[][]=new boolean[9][9];
        boolean col[][]=new  boolean[9][9];
        boolean boxId[][]=new boolean[9][9];
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char c=board[i][j];
                if(c=='.')continue;
                int ch=c-'1';
                int id=(i/3)*3+j/3;
                if(row[i][ch]||col[j][ch]||boxId[id][ch]) return false;
                row[i][ch]=true;
                col[j][ch]=true;
                boxId[id][ch]=true;
            }
        }
        return true;
    }
}