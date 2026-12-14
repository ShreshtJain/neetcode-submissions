class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n= grid.length;
        int m = grid[0].length;
       int[] node = new int[2];
       Queue<int[]> q = new LinkedList<>();

       for(int i=0;i<n;i++)
       {
        for(int j=0;j<m;j++)
        {
            if(grid[i][j]==0)
            {
                int[] arr= {i,j};
                q.offer(arr);
            }
        }
       }

       while(!q.isEmpty())
       {
        int[] u = q.poll();
        int i = u[0];
        int j = u[1];
        int newD = grid[i][j]+1;

        if(i>0 && (grid[i-1][j]==Integer.MAX_VALUE || newD< grid[i-1][j]))
        {
                grid[i-1][j]=newD;
                q.offer(new int[]{i-1,j});
        }
        if(j>0 && (grid[i][j-1]==Integer.MAX_VALUE || newD< grid[i][j-1]))
        {
                grid[i][j-1]=newD;
                q.offer(new int[]{i,j-1});
        }
        if(i<n-1 && (grid[i+1][j]==Integer.MAX_VALUE|| newD< grid[i+1][j]))
        {
                grid[i+1][j]=newD;
                q.offer(new int[]{i+1,j});
        }
        if(j<m-1 && (grid[i][j+1]==Integer.MAX_VALUE || newD< grid[i][j+1]))
        {
                grid[i][j+1]=newD;
                q.offer(new int[]{i,j+1});
        }
       } 
    }
}
