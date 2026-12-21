class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;

        if(word.length() > m * n) return false;

        int[] freq = new int[128];

        for(char[] row : board){
            for(char ch : row){
                freq[ch]++;
            }
        }

        for(char ch : word.toCharArray()){
            if(freq[ch] == 0) return false;
        }

        if(freq[word.charAt(0)] > freq[word.charAt(word.length()-1)]){
            word = new StringBuilder(word).reverse().toString();
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(solve(i, j, board, 0, word)){
                    return true;
                }
            }
        }

        return false;
    }

    private boolean solve(int i, int j, char[][] board, int num, String word){
        if(num == word.length()) return true;

        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length){
            return false;
        }

        if(board[i][j] != word.charAt(num)) return false;

        char temp = board[i][j];
        board[i][j] = '#';

        boolean found = solve(i+1, j, board, num+1, word) ||
                       solve(i-1, j, board, num+1, word) ||
                       solve(i, j+1, board, num+1, word) ||
                       solve(i, j-1, board, num+1, word);

        board[i][j] = temp;

        return found;
    }
}