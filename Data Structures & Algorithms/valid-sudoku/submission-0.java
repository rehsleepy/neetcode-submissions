class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<Character> set = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    if(set.contains(board[i][j])){
                        return false;
                    }
                    set.add(board[i][j]);
                }
            }
        }
        for(int i=0;i<9;i++){
            HashSet<Character> set = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[j][i]!='.'){
                    if(set.contains(board[j][i])){
                        return false;
                    }
                    set.add(board[j][i]);
                }
            }
        }
        for(int row=0;row<9;row+=3){
            for(int col=0;col<9;col+=3){
                HashSet<Character> set = new HashSet<>();
                for(int p=row;p<row+3;p++){
                    for(int q=col;q<col+3;q++){
                        if(board[p][q]!='.'){
                            if(set.contains(board[p][q])){
                                return false;
                            }
                            set.add(board[p][q]);
                        }
                    }
                }
            }
        }
        return true;
    }
}
