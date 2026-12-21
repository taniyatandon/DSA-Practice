class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(solve(i,j,board,0,word.toCharArray())){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean solve(int i,int j,char[][] board,int num,char[] word){
        if(i<0 || j<0 || i>=board.length || j>=board[0].length){
            return false;
        }

        if(board[i][j]!=word[num]){
            return false;
        }

        if(num==word.length-1){
            return true;
        }

        char temp=board[i][j];
        board[i][j]='#';

        boolean found=solve(i+1,j,board,num+1,word) ||
                     solve(i,j+1,board,num+1,word) ||
                     solve(i-1,j,board,num+1,word) ||
                     solve(i,j-1,board,num+1,word);

        board[i][j]=temp;

        return found;
    }
}