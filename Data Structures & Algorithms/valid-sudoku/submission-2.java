class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer,Set<Character>> row = new HashMap<Integer,Set<Character>>();
        HashMap<Integer,Set<Character>> col = new HashMap<Integer,Set<Character>>();
        HashMap<Integer,Set<Character>> square = new HashMap<Integer,Set<Character>>();

        for(int i=0;i<9;i++)
        {
            row.put(i,new HashSet<Character>());
            col.put(i,new HashSet<Character>());
            square.put(i,new HashSet<Character>());
        }

        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(board[i][j]=='.')
                    continue;
                
                char ch = board[i][j];
                int sqIndex = (i/3)*3 +j/3;
                
                if(row.get(i).contains(ch) || 
                    square.get(sqIndex).contains(ch) ||
                    col.get(j).contains(ch))
                    return false;
                
                row.get(i).add(ch);
                col.get(j).add(ch);
                square.get(sqIndex).add(ch);
            }
        }

        return true;
    }
}
