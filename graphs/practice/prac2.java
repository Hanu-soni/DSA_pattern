class Solution {
    public int orangesRotting(int[][] grid) {
        //find position of all rotten orange and add them to queue
        //int[][] direction=new int[4][2];
        int[][] directions = { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
        Queue<int[]> queue=new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
               if(grid[i][j]==2){
                 queue.add(new int[]{i,j});
               }
            }
        }
       // System.out.println("queue-size-init"+queue.size());
        //traverse through queue
        int time=0;
        while(!queue.isEmpty()){
            int len=queue.size();
            time++;
            while(len-->0){
               //traverse four directions
               int[] curr=queue.poll();
               for(int[] dir:directions){
                int x=dir[0]+curr[0],y=dir[1]+curr[1];
                if(x>=0 && x<grid.length && y>=0 && y<grid[0].length && grid[x][y]==1){
                    grid[x][y]=2;
                    queue.add(new int[]{x,y});
                }
               }
        }
        }
         for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }

        return Math.max(0, time - 1);
        // return time;
        //visit all items in queue and add new items inn queue
    }
}