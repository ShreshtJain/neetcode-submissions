class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer,Set<Character>> freq = new HashMap<Integer,Set<Character>>();
        for(int i=0;i<9;i++)
        {
            freq.put(i,new HashSet<Character>());
        }

        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(freq.get(i).contains(board[i][j]))
                    return false;
                if(board[i][j]!='.')
                    freq.get(i).add(board[i][j]);
            }
        }

        freq = new HashMap<Integer,Set<Character>>();
        for(int i=0;i<9;i++)
        {
            freq.put(i,new HashSet<Character>());
        }

        for(int j=0;j<9;j++)
        {
            for(int i=0;i<9;i++)
            {
                if(freq.get(j).contains(board[i][j]))
                    return false;
                if(board[i][j]!='.')
                    freq.get(j).add(board[i][j]);
            }
        }

        freq = new HashMap<Integer,Set<Character>>();
        for(int i=0;i<9;i++)
        {
            freq.put(i,new HashSet<Character>());
        }

        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                int index = (i/3)*3 +j/3;
                if(freq.get(index).contains(board[i][j]))
                    return false;
                if(board[i][j]!='.')
                    freq.get(index).add(board[i][j]);
            }
        }

        return true;
    }
}
